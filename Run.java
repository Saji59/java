import java.util.InputMismatchException;
import java.util.Scanner;

public class Run {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        showMainMenu();
    }

    public static void showMainMenu(){
        boolean exit = false;
        while (!exit) {
            System.out.println("\n Main Menu");
            System.out.println("================");
            System.out.println("1. Bus Managment");
            System.out.println("2. Customer Managment");
            System.out.println("3. Exit");
            System.out.println("Enter your choice");

            int choice = getInput();
            switch (choice) {
                case 1:
                   Bus.showMenu();
                    break;
                case 2:
                    Customer.showMenu();
                    break;
                case 3:
                    exit =true;
                    System.out.println("Exiting....");
                default:
                System.out.println("Invalid Choice. Please enter a number between 1 and 3");
            }    
    
        }
    }


    public static int getInput(){
        int input = -1;
        while (input == -1) {
            try{
                input = scanner.nextInt();
                //scanner.nextInt();//Consume newline cherector left by nextInt()
            }catch(InputMismatchException e){
                System.out.println("Invalid input. Please enter a valid integer");
                scanner.nextInt();//Consume the valid input
            }
        }
        return input;
    }
}