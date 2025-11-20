package views;

import java.util.Scanner;
import utils.InputUtil;

public class CRMenuView {
    /** 
     * @param sc
     * @return int
     */
    public int displayMenu(Scanner sc) {
        System.out.println("\n--- Company Representative Menu ---");
        System.out.println("1. View My Created Internships");
        System.out.println("2. Filter Settings");
        System.out.println("3. Create New Internship");
        System.out.println("4. View/Process Applications for my Internships");
        System.out.println("5. Toggle Internship Visibility");
        System.out.println("6. Change Slots");
        System.out.println("7. Change Password");
        System.out.println("8. Logout");
        return InputUtil.getValidatedChoice(sc, 1, 8);
    }
}