class prac_problem_3_1 {
    public static void main(String[] args) {
        double[] numbers = { 10.5, 20.0, 30.5, 40.0, 50.0 };
        double sum = 0;

        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }

        double average = sum / numbers.length;
        System.out.println("Average = " + average);
    }
}
