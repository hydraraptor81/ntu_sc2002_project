package views;

import java.util.Scanner;
import utils.InputUtil;

public class CCStaffMenuView {
    /** 
     * @param sc
     * @return int
     */
    public int displayMenu(Scanner sc) {
        System.out.println("\n--- CC Staff Menu ---");
        System.out.println("1. Approve Company Representatives");
        System.out.println("2. Approve Internship Opportunities");
        System.out.println("3. Approve Withdrawals");
        System.out.println("4. Filter Settings");
        System.out.println("5. View All Internships (Report)");
        System.out.println("6. View All Students");
        System.out.println("7. View All Company Reps");
        System.out.println("8. Change Password");
        System.out.println("9. Logout");
        return InputUtil.getValidatedChoice(sc, 1, 9);
    }
}