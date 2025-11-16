package models2;

import views.handler.MenuHandler;

public abstract class User {
    protected String Name, Password;
    protected final String UserID;
    protected UserPreferences prefs = new UserPreferences();

    public User(String UserID, String Name, String Password){
        this.UserID = UserID;
        this.Name = Name;
        this.Password = Password;
        this.prefs.setDefault();
    }

    public String getName() {return Name;}
    public String getUserID() {return UserID;}
    public String getPassword() {return Password;} 
    public UserPreferences getPrefs() {return this.prefs;}

    public void updateName(String Name) {
        this.Name = Name;
    }

    public boolean login(String Password){
        return this.Password.equals(Password);
    }
    public void logout(){
    };
    public boolean changePassword(String oldPassword, String newPassword){
        if(this.Password.equals(oldPassword)){
            this.Password = newPassword;
            return true;
        }
        return false;
    };
    public void displayDashboard(){
        System.out.println("Welcome to the Internship portal Dashboard, " + this.Name);
    }
    public abstract MenuHandler getMenuHandler();
}