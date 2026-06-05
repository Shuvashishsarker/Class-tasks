class LeapYearAndSeries {
    public static void main(String[] args) {
        int year = 2026;
        if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is NOT a Leap Year");
        }

        System.out.println("\nEven series (for-loop):");
        for (int i = 2; i <= 20; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.println("Odd series (for-loop):");
        for (int i = 1; i < 20; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.println("\nEven series (while-loop):");
        int i = 2;
        while (i <= 20) {
            System.out.print(i + " ");
            i += 2;
        }
        System.out.println();

        System.out.println("Odd series (while-loop):");
        i = 1;
        while (i < 20) {
            System.out.print(i + " ");
            i += 2;
        }
        System.out.println();

        System.out.println("\nEven series (do-while loop):");
        i = 2;
        do {
            System.out.print(i + " ");
            i += 2;
        } while (i <= 20);
        System.out.println();

        System.out.println("Odd series (do-while loop):");
        i = 1;
        do {
            System.out.print(i + " ");
            i += 2;
        } while (i < 20);
        System.out.println();

        int sumEven = 0, sumOdd = 0;

        for (i = 2; i <= 20; i += 2)
            sumEven += i;
        for (i = 1; i < 20; i += 2)
            sumOdd += i;
        System.out.println("\n");
        System.out.println("Sum of Even series = " + sumEven);
        System.out.println("Sum of Odd series = " + sumOdd);
    }
}
