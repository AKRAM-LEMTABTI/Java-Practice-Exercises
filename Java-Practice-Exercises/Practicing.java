import java.util.Scanner;

public class Practicing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("======== PRACTICING JAVA ========");
        System.out.println(" 1- Sum 1..n");
        System.out.println("2- Multiplication Table");
        System.out.println("3- Reverse a String");
        System.out.print("Choose an exercise (1 OR 2 OR 3): ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1 -> {
                int number;
                do {
                    System.out.print("Please enter a positive number: ");
                    number = sc.nextInt();
                } while (number <= 0);

                int sum = 0;
                for (int index = 1; index <= number; index++) {
                    sum += index;
                }

                System.out.println("The final sum is: " + sum);
            }

            case 2 -> {
                int num;
                do {
                    System.out.print("Enter a positive number: ");
                    num = sc.nextInt();
                } while (num <= 0);

                for (int i = 1; i <= 10; i++) {
                    System.out.println(num + " x " + i + " = " + (num * i));
                }
            }

            case 3 -> {
                sc.nextLine(); 
                System.out.print("Enter a word or sentence: ");
                String input = sc.nextLine();

                String reversed = "";
                for (int i = input.length() - 1; i >= 0; i--) {
                    reversed += input.charAt(i);
                }

                System.out.println("Reversed: " + reversed);
            }

            default -> System.out.println("Invalid choice!");
        }

        System.out.println("======== END ========");
        sc.close();
    }
}
