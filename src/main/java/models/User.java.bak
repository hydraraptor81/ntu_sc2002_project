package models;

public abstract class User {
    protected String Name, Password;
    protected final String UserID;

    public User(String UserID, String Name, String Password){
        this.UserID = UserID;
        this.Name = Name;
        this.Password = Password;
    }
    public String getName() {return Name;}
    public String getUserID() {return UserID;}
    public String getPassword() {return Password;}
    public String UpdateName(String Name) {
        this.Name = Name;
        return "Name Updated Successfully";
    }
    public boolean login(String UserID, String Password){
        if(this.UserID.equalsIgnoreCase(UserID) && this.Password.equals(Password)){
            System.out.println("Login Successful");
            return true;
        }
        return false;
    }
    public boolean logout(String UserID){
        if(this.UserID.equalsIgnoreCase(UserID)){
            System.out.println("Logout Successful");
            return true;
        }
        System.out.println("Logout Failed");
        return false;
    };

    public boolean changePassword(String UserID, String oldPassword, String newPassword){
        if(this.UserID.equalsIgnoreCase(UserID) && this.Password.equals(oldPassword)){
            this.Password = newPassword;
            System.out.println("Password Changed Successfully");
            return true;
        }
        System.out.println("Password Change Failed");
        return false;
    };

    public boolean dashboard(){
        System.out.println("Welcome to the Internship portal Dashboard, " + this.Name);
        return true;
    }
}
