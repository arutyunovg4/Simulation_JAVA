package petproject;

import java.util.Scanner;

public class InputReader {
    Scanner scanner = new Scanner(System.in);

    public int inputMapSize() {
        System.out.println("Enter the game field size from 10 to 20");
        while (true) {
            if (scanner.hasNextInt()) {
                int number = scanner.nextInt();
                if (number > 20 || number < 10) {
                    System.out.println("The input number must be from 10 to 20!");
                } else {
                    return number;
                }
            } else {
                System.out.println("Error! Please enter a valid number.");
                scanner.next();
            }
        }
    }

}
