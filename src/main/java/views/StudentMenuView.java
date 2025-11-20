package views;

import java.util.Scanner;
import utils.InputUtil;

public class StudentMenuView {
    /** 
     * @param sc
     * @return int
     */
    public int displayMenu(Scanner sc) {
        System.out.println("\n--- Student Menu ---");
        System.out.println("1. View All Internships");
        System.out.println("2. View My Applications");
        System.out.println("3. Apply for Internship");
        System.out.println("4. Withdraw Application");
        System.out.println("5. Accept Internship Offer");
        System.out.println("6. Filter Settings");
        System.out.println("7. Change Password");
        System.out.println("8. Logout");
        return InputUtil.getValidatedChoice(sc, 1, 8);
    }
}