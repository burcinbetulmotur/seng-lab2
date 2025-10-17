import java.util.Scanner;

public class ConvertDay {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a day number (1-7)");
        int daynumber = scanner.nextInt();

        String dayName = null;
            switch (daynumber){
                case 1:
                    dayName = "Mondey";
                    break;
                case 2:
                    dayName = "Tuesday";
                    break;
                case 3:
                    dayName = "Wednesday";
                    break;
                case 4:
                    dayName = "Thursday";
                    break;
                case 5:
                    dayName = "Friday";
                    break;
                case 6:
                    dayName = "Saturday";
                    break;
                case 7:
                    dayName = "Sunday";
                    break;
            }
            System.out.println("Day " + daynumber + ": " + dayName) ;
        }


    }



