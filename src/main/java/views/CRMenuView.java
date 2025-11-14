package views;

import java.util.Scanner;
import utils.InputUtil;

public class CRMenuView {
    public int displayMenu(Scanner sc) {
        System.out.println("\n--- Company Representative Menu ---");
        System.out.println("1. View My Created Internships");
        System.out.println("2. Create New Internship");
        System.out.println("3. View/Process Applications for my Internships");
        System.out.println("4. Logout");
        return InputUtil.getValidatedChoice(sc, 1, 4);
    }
} 