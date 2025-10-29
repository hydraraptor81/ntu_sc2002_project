package src;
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
    public String login(String UserID, String Password){
        if(this.UserID.equals(UserID) && this.Password.equals(Password)){
            return "Login Successful";
        }
        return "Login Failed";
    }
    public String logout(String UserID){
        if(this.UserID.equals(UserID)){
            return "Logout Successful";
        }
        return "Logout Failed";
    };

    public String changePassword(String UserID, String oldPassword, String newPassword){
        if(this.UserID.equals(UserID) && this.Password.equals(oldPassword)){
            this.Password = newPassword;
            return "Password Changed Successfully";
        }
        return "Password Change Failed";
    };
}
