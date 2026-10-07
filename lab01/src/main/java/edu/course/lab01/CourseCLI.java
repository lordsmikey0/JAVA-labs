package edu.course.lab01;


public class CourseCLI {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Choose one of methods: prime | palindrome | average");
            return;
        }

        String command = args[0];

        switch (command) {
            case "prime":
                int number = Integer.parseInt(args[1]);
                System.out.println(CourseToolkit.isPrime(number));
                break;

            case "palindrome":
                String text = args[1];
                System.out.println(CourseToolkit.isPalindrome(text));
                break;

            case "average":
                int[] values = new int[args.length - 1];

                for (int i = 1; i < args.length; i++) {
                    values[i - 1] = Integer.parseInt(args[i]);
                }

                System.out.println(CourseToolkit.average(values));
                break;

            default:
                System.out.println("[ERROR]: Invalid command");
        }
    }
}
