package encapsulation;

public class Userlogin {
	private String username;
	private String password;
	
	public Userlogin(String username, String password) {
    this.username=username;
    this.password=password;
	}
	public String getUsername() {
		return username;
	}
	public String getpswd() {
		return password;
	}
	public void updatepassword(String newpassword){
	password=newpassword;
	System.out.println("Password updated successfully");
	}
	public boolean login(String uName, String pswd) {
    if(username.equals(uName)&&password.equals(pswd)) {
    return true;	
    }
    else {
    return false;	
    }
	}
	public static void main(String[] args) {
    Userlogin ul = new Userlogin("Dinesh", "dinesh@123");
	System.out.println(ul.getUsername());
	System.out.println(ul.getpswd());
	ul.updatepassword("Deena@2025"); 
	System.out.println(ul.getpswd());
	
	if(ul.login("Dinesh", "Deena@2025")) {
		System.out.println("Login Successfully!!");
	}
	else {
		System.out.println("Login Failled!!");
	}
	}
}

	


