import java.util.Scanner;

public class CoffeShop {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Which coffe do you want? (A-C-L-E");
        String choice = scanner.nextLine().toUpperCase();

        switch (choice){
            case "A":
                System.out.println("You select Americano you will pay 3$.");
                break;
            case "C":
                System.out.println("You select Cappuccino you will pay 3.75$.");
                break;
            case "L":
                System.out.println("You select Latte you will pay 4$.");
                break;
            case "E":
                System.out.println("You select Espresso you will pay 2.50$.");
                break;
            default:
                System.out.println("Invalid choice.");
        }

    }
}
