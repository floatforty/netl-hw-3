import java.util.Scanner;

public class Main {
    static boolean isLeap(int year) {
        if (year % 400 == 0) return true; 
        else if (year % 100 == 0) return false;
        return (year % 4 == 0);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        boolean guessIsCorrect = true;
        int correctGuesses = 0;
        int yearQuery = 0, daysGuessed = 0, queryDays = 0;
        while (guessIsCorrect) {
            System.out.print("Введите год (yyyy): ");
            yearQuery = scanner.nextInt();
            queryDays = 365 + (isLeap(yearQuery) ? 1 : 0);

            System.out.print("Введите количество дней: ");
            daysGuessed = scanner.nextInt();
            if (daysGuessed == queryDays) {
                System.out.println("Правильно!");
                correctGuesses += 1;
                continue;
            }
            else {
                System.out.println("Неправильно! В этом году " + queryDays + " дней!");
                break;
            }
        }
        scanner.close();

        System.out.println("Набрано очков: " + correctGuesses);
    }
}