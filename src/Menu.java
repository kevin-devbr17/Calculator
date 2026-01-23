import java.util.*;
import java.util.Scanner;
public class Menu {
    public static void menu(){
        Scanner scan = new Scanner(System.in);
        int choice;

        System.out.println("1. Add");
        System.out.println("2. Subtract");
        System.out.println("3. Multiply");
        System.out.println("4. Divide");
        System.out.println("5. Exit");

        choice = scan.nextInt();

        if(choice >= 1 && choice <= 4){
            System.out.println("Choose first number: ");
            double firstNum = scan.nextDouble();
            System.out.println("Choose second number: ");
            double secNum = scan.nextDouble();
            double result = 0;

            switch (choice){
                case 1: result = Operations.add(firstNum, secNum);
                break;
                case 2: result = Operations.subtract(firstNum, secNum);
                break;
                case 3: result = Operations.multiply(firstNum, secNum);
                break;
                case 4: result = Operations.divide(firstNum, secNum);
                break;
            }
            System.out.println("Result: " + result);

        } else if (choice == 5) {
            System.out.println("Exited Calculator. ");
        }
    }
}
