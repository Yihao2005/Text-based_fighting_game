package util;

import java.util.Scanner;

public final class ConsoleInput {
    // All console flows share this reader. Do not close System.in.
    private static final Scanner SCANNER = new Scanner(System.in);

    private ConsoleInput() {}

    public static Scanner scanner() {
        return SCANNER;
    }

    public static String readLine() {
        return SCANNER.nextLine();
    }

    public static String readLine(String prompt) {
        System.out.print(prompt);
        System.out.flush();
        return readLine();
    }

    public static int readInt(Scanner scanner) {
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter an integer!");
            }
        }
    }
}
