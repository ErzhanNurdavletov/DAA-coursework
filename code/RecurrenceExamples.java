public class RecurrenceExamples {
    private static void decreasingConstant(int n) {
        if (n > 0) {
            System.out.println(n);
            decreasingConstant(n - 1);
        }
    }

    private static void decreasingLinearWork(int n) {
        if (n > 0) {
            for (int i = 0; i < n; i++) {
                System.out.println(n);
            }
            decreasingLinearWork(n - 1);
        }
    }

    private static void decreasingLogWork(int n) {
        if (n > 0) {
            for (int i = 1; i < n; i *= 2) {
                System.out.println(n);
            }
            decreasingLogWork(n - 1);
        }
    }

    private static void decreasingTwoCalls(int n) {
        if (n > 0) {
            System.out.println(n);
            decreasingTwoCalls(n - 1);
            decreasingTwoCalls(n - 1);
        }
    }

    private static void dividingConstant(int n) {
        if (n > 1) {
            System.out.println(n);
            dividingConstant(n / 2);
        }
    }

    private static void dividingLinearWork(int n) {
        if (n > 1) {
            for (int i = 0; i < n; i++) {
                System.out.println(n);
            }
            dividingLinearWork(n / 2);
        }
    }

    private static void dividingTwoCalls(int n) {
        if (n > 1) {
            for (int i = 0; i < n; i++) {
                System.out.println(n);
            }
            dividingTwoCalls(n / 2);
            dividingTwoCalls(n / 2);
        }
    }

    public static void main(String[] args) {
        if (args.length < 1 || args.length > 2) {
            System.err.println("Usage: java RecurrenceExamples <function-number 1-7> [n]");
            return;
        }

        int function = Integer.parseInt(args[0]);
        int n = args.length == 2 ? Integer.parseInt(args[1]) : 8;
        if (function < 1 || function > 7 || n < 0 || n > 100) {
            System.err.println("Choose function 1-7 and n from 0 to 100.");
            return;
        }
        if (function == 4 && n > 12) {
            System.err.println("Function 4 is limited to n <= 12 because it makes exponentially many calls.");
            return;
        }

        switch (function) {
            case 1 -> decreasingConstant(n);
            case 2 -> decreasingLinearWork(n);
            case 3 -> decreasingLogWork(n);
            case 4 -> decreasingTwoCalls(n);
            case 5 -> dividingConstant(n);
            case 6 -> dividingLinearWork(n);
            case 7 -> dividingTwoCalls(n);
            default -> throw new IllegalStateException("Validated function number unexpectedly changed.");
        }
    }
}