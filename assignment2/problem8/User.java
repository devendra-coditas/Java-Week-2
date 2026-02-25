package assignment2.problem8;

import java.io.Serializable;

public class User implements Serializable{
	String username;
	transient String password;
	String email;
	
	public User(String username, String password, String email) {
		this.username = username;
		this.password = password;
		this.email = email;
	}

	@Override
	public String toString() {
		return "User [username=" + username + ", password=" + password + ", email=" + email + "]";
	}
	
	
	

}
