package services;

import models2.CR;
import models2.User;
import repo.Repository;

public class AuthService {

    /** 
     * @param email
     * @param repo
     * @return boolean
     */
    private boolean isEmailUnique(String email, Repository repo) {
        for (User user : repo.getUsers()) {
            if (user.getUserID().equalsIgnoreCase(email)) {
                return false;
            }
        }
        for (CR cr : repo.getPendingCompanyReps()) {
            if (cr.getUserID().equalsIgnoreCase(email)) {
                return false;
            }
        }
        return true;
    }

    /** 
     * @param repo
     * @param email
     * @param name
     * @param password
     * @param companyName
     * @param department
     * @param position
     * @return String
     */
    public String registerCR(Repository repo, String email, String name,
                             String password, String companyName,
                             String department, String position) {

        if (!isEmailUnique(email, repo)) {
            return "Email already exists. Registration failed.";
        }

        CR newCR = new CR(email, name, companyName, department,
        position,false, password);
        repo.getPendingCompanyReps().add(newCR);

        return "Registration Successful! Your account is pending approval.";
    }

    /** 
     * @param repo
     * @param userID
     * @param password
     * @return User
     */
    public User login(Repository repo, String userID, String password) {
        for (User user : repo.getUsers()) {
            if (user.getUserID().equalsIgnoreCase(userID)) {
                if (user.login(password)) {
                    return user;
                } else {
                    return null;
                }
            }
        }
        return null;
    }

    /** 
     * @param currentUser
     * @param oldPassword
     * @param newPassword
     * @return String
     */
    public String changePassword(User currentUser, String oldPassword,
    String newPassword) {
        if (currentUser.changePassword(oldPassword, newPassword)) {
            return "Password changed successfully.";
        } else {
            return "Password change failed. Old password may be incorrect.";
        }
    }
}
