package models2;

public abstract class User {
    protected String name, password;
    protected final String userID;
    protected UserPreferences prefs = new UserPreferences();

    public User(String UserID, String Name, String Password){
        this.userID = UserID;
        this.name = Name;
        this.password = Password;
        this.prefs.setDefault();
    }

    public String getName() {return name;}
    public String getUserID() {return userID;}
    public String getPassword() {return password;} 
    public UserPreferences getPrefs() {return this.prefs;}

    public void updateName(String Name) {
        this.name = Name;
    }

    public boolean login(String Password){
        return this.password.equals(Password);
    }

    public void logout(){
    };

    public boolean changePassword(String oldPassword, String newPassword){
        if(this.password.equals(oldPassword)){
            this.password = newPassword;
            return true;
        }
        return false;
    };
}