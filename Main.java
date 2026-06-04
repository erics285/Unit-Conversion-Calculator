import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //prompts
        Scanner scanner = new Scanner(System.in);
        double length = 0;
        double newLength = 0;
        int choice = 0;

        while (choice != 1 && choice != 2) {
            System.out.println("Unit Conversions:");
            System.out.println("1 for inches to centimeters");
            System.out.println("2 for centimeters to inches");
            System.out.println("Enter either 1 or 2");
            choice = scanner.nextInt();
        }


        //Option 1
        if (choice == 1) {
            System.out.println("Enter the length in inches");
            length = scanner.nextDouble();
            newLength = length * 2.54;
            System.out.println("The length is " + newLength + " centimeters");
        }

        //Option 2
        else if (choice == 2) {
            System.out.println("Enter the length is centimeters");
            length = scanner.nextDouble();
            newLength = length / 2.54;
            System.out.println("The length is " + newLength + " inches");
        }

        scanner.close();
        }
    }