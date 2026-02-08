package com.ModelLogin;

public class ModelLogin {
	private String firstname;
	private String username;
	private String password;
	
	
	
	public ModelLogin() {
		
	}
	public ModelLogin(String firstname,String username,String password) {
		this.firstname = firstname;
		this.username =username;
		this.password=password;
	}
	
	
	
	
	@Override
	public String toString() {
		return "RegisterModel [firstname=" + firstname + ", username=" + username + ", password=" + password + "]";
	}
	/**
	 * @return the firstname
	 */
	public String getFirstname() {
		return firstname;
	}
	/**
	 * @param firstname the firstname to set
	 */
	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}
	/**
	 * @return the username
	 */
	public String getUsername() {
		return username;
	}
	/**
	 * @param username the username to set
	 */
	public void setUsername(String username) {
		this.username = username;
	}
	/**
	 * @return the password
	 */
	public String getPassword() {
		return password;
	}
	/**
	 * @param password the password to set
	 */
	public void setPassword(String password) {
		this.password = password;
	}

}
