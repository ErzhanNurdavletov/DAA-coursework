# Recurrence Relations and the Master Theorem

## Purpose and assumptions

This coursework analyzes the seven recursive functions in the assignment. For each one, the recurrence is derived from the work done in one call and the recursive calls it makes. The recurrence is then solved by expansion or a recursion tree and checked against the appropriate theorem.

Unless stated otherwise, `n` is a non-negative integer, logarithms are base 2, the base case takes constant time, and the bounds are asymptotic. Each print statement is counted as constant work, matching the recurrences given in the assignment. For the divide-and-conquer trees, assume `n` is a power of 2 to make the level sizes exact. Floors and ceilings do not change the final asymptotic bounds.

## Task 1: Decreasing functions

A call with input `n` recurses on `n - 1`, so the recursion has `n` levels up to a constant-size base case. The local work comes from the print statement and any loop.

| Function | Recurrence | `a`, `b`, `f(n)` in `T(n)=aT(n-b)+f(n)` | Depth | Result |
|---|---|---|---:|---|
| 1 | `T(n)=T(n-1)+1` | `a=1`, `b=1`, `f(n)=1` | `n` | `Theta(n)` |
| 2 | `T(n)=T(n-1)+n` | `a=1`, `b=1`, `f(n)=n` | `n` | `Theta(n^2)` |
| 3 | `T(n)=T(n-1)+log n` | `a=1`, `b=1`, `f(n)=Theta(log n)` | `n` | `Theta(n log n)` |
| 4 | `T(n)=2T(n-1)+1` | `a=2`, `b=1`, `f(n)=1` | `n` | `Theta(2^n)` |

### Function 1: `T(n)=T(n-1)+1`

There is one recursive call and constant non-recursive work. Expanding gives `T(n)=T(0)+1+1+...+1`, with `n` added units. Therefore `T(n)=Theta(n)`. Its tree is a single chain with one node per level and one unit of work at each level. The decreasing-recurrence method sums the local costs over `n` levels and gives the same result.

### Function 2: `T(n)=T(n-1)+n`

The loop prints `n` times, then there is one call on `n-1`. The total work is `n+(n-1)+...+2+1 = n(n+1)/2`, so `T(n)=Theta(n^2)`. The recursion tree is one chain, but the costs shrink from `n` to `1`. The decreasing-recurrence method sums this arithmetic series and agrees with the manual expansion.

### Function 3: `T(n)=T(n-1)+log n`

The loop doubles `i` on each iteration, so it runs `Theta(log n)` times. There is one call on `n-1`, giving the stated recurrence. The total is `log n + log(n-1) + ... + log 1 = log(n!)`. By Stirling's approximation, `log(n!)=Theta(n log n)`. The tree is a chain with decreasing logarithmic cost. Summation gives `Theta(n log n)`, matching the theorem-style decreasing-recurrence analysis.

### Function 4: `T(n)=2T(n-1)+1`

Each non-base call makes two calls on `n-1` and does constant local work. At level `i`, there are `2^i` calls, each with constant work. There are `n` non-base levels, so the internal work is `1+2+4+...+2^(n-1)=2^n-1`; the base leaves also number `2^n`. Thus `T(n)=Theta(2^n)`. Expanding the decreasing recurrence also produces a geometric sum, with the same exponential result.

### General decreasing-recurrence method

For `T(n)=aT(n-b)+f(n)`, where `b` is a positive constant, each recursive step reduces the input by `b`. After about `n/b` steps, recursion reaches the base case. Expanding gives

`T(n) = a^m T(base) + sum from i=0 to m-1 of a^i f(n-i*b)`, where `m=Theta(n/b)`.

This form shows the roles of the parameters: `a` controls how many branches are created, `b` controls the depth, and `f(n)` is the work outside recursion. When `a=1`, add the local costs along the chain. When `a>1`, the number of nodes grows geometrically; for Function 4, this makes the total exponential. The four results above match their direct expansions and recursion trees.

## Task 2: Dividing functions

Each recursive call uses `n/2`, so the input size at level `i` is `n/2^i`. Recursion stops after `log n` divisions, when the size is at most 1.

| Function | Recurrence | `a`, `b`, `f(n)` in `T(n)=aT(n/b)+f(n)` | Tree height | Master Theorem result |
|---|---|---|---:|---|
| 1 | `T(n)=T(n/2)+1` | `a=1`, `b=2`, `f(n)=1` | `log n` | Case 2: `Theta(log n)` |
| 2 | `T(n)=T(n/2)+n` | `a=1`, `b=2`, `f(n)=n` | `log n` | Case 3: `Theta(n)` |
| 3 | `T(n)=2T(n/2)+n` | `a=2`, `b=2`, `f(n)=n` | `log n` | Case 2: `Theta(n log n)` |

### Function 1: `T(n)=T(n/2)+1`

There is one child per node. Level `i` has one call of size `n/2^i` and constant work, so the total is `1+1+...+1` over `Theta(log n)` levels: `Theta(log n)`. For the Master Theorem, `n^(log_2 1)=1`; `f(n)=1` is equal to this boundary function. Case 2 gives `Theta(log n)`, the same as the tree.

### Function 2: `T(n)=T(n/2)+n`

There is one child at each level. The work per level is `n`, `n/2`, `n/4`, ..., `1`. The geometric sum is less than `2n` and at least `n`, so the result is `Theta(n)`. Here `n^(log_2 1)=1`, and `f(n)=n` is polynomially larger. The regularity condition holds because `a f(n/b)=n/2 <= c f(n)` for `c=1/2<1`; therefore Master Theorem Case 3 also gives `Theta(n)`.

### Function 3: `T(n)=2T(n/2)+n`

Every node has two children. Level `i` has `2^i` calls of size `n/2^i`; each does `n/2^i` work. The level total is therefore `2^i * (n/2^i)=n`. There are `Theta(log n)` levels, so the total is `Theta(n log n)`. The Master Theorem boundary is `n^(log_2 2)=n`, equal to `f(n)=n`. Case 2 gives `Theta(n log n)`, matching the tree.

### Master Theorem used for Task 2

For `T(n)=aT(n/b)+f(n)`, compare `f(n)` with `n^(log_b a)`:

1. If `f(n)` is polynomially smaller, the leaves dominate: `Theta(n^(log_b a))`.
2. If `f(n)` matches the boundary (or the standard logarithmic extension), multiply the boundary by one logarithm: for these examples, `Theta(n^(log_b a) log n)`.
3. If `f(n)` is polynomially larger and the regularity condition holds, the outside work dominates: `Theta(f(n))`.

The three dividing functions use Cases 2, 3, and 2, respectively. Their recursion-tree totals agree with the theorem.

## Comparison and key results

For decreasing inputs, a single recursive call makes a chain; total time is the sum of costs along that chain. Two calls on `n-1` create exponentially many calls, so even constant work per call gives `Theta(2^n)`. For dividing inputs, the height is logarithmic, but the total depends on both the number of children and the work per level: constant work on one branch gives `Theta(log n)`, shrinking linear work on one branch gives `Theta(n)`, and two branches with linear total work per level give `Theta(n log n)`.

| Recurrence | Final bound |
|---|---|
| `T(n)=T(n-1)+1` | `Theta(n)` |
| `T(n)=T(n-1)+n` | `Theta(n^2)` |
| `T(n)=T(n-1)+log n` | `Theta(n log n)` |
| `T(n)=2T(n-1)+1` | `Theta(2^n)` |
| `T(n)=T(n/2)+1` | `Theta(log n)` |
| `T(n)=T(n/2)+n` | `Theta(n)` |
| `T(n)=2T(n/2)+n` | `Theta(n log n)` |

## Java implementation

The seven methods are in `code/RecurrenceExamples.java`. Run one example at a time so that the printed output stays manageable:

```text
cd code
javac RecurrenceExamples.java
java RecurrenceExamples <function-number> [n]
```

The function numbers are 1-4 for the decreasing functions and 5-7 for the dividing functions. The default input is 8. For example, `java RecurrenceExamples 3 8` runs the third decreasing function. Function 4 is limited to `n <= 12` because its number of calls grows exponentially.

Recursion-tree diagrams are in `images/`.

## Resources

- `Recurrence_Relations_Coursework.pdf`, supplied coursework specification.
- The derivations and bounds in this report are worked out from the recurrences and standard Master Theorem definitions; no additional sources were used.