package views;

import java.util.Scanner;
import utils.InputUtil; // Assuming you have this

public class MainMenuView {
    /** 
     * @param sc
     * @return int
     */
    public int displayMenu(Scanner sc) {
        System.out.println("\n=== Welcome to the Internship Portal ===");
        System.out.println("1. Login");
        System.out.println("2. Register as Company Representative");
        System.out.println("3. Exit");
        // Use your InputUtil to get a validated choice
        return InputUtil.getValidatedChoice(sc, 1, 3);
    }
}