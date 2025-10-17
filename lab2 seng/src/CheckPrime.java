import java.util.Scanner;

public class CheckPrime {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int number = scanner.nextInt();
        boolean prime = isPrime(number);

        if (prime) {
            System.out.println("The number is prime.");
        } else {
            System.out.println("The number is not prime.");
        }
        
    }

    public static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        } else if (number == 2) {
            return true;
        } else if (number % 2 == 0) {
            return false;
        }else {
            for (int i = 3; i <= Math.sqrt(number); i++) {
                if (number % i == 0) {
                    return false;

                }

            }
            return true;

        }
    }
}



