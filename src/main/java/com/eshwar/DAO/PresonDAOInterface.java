package com.eshwar.DAO;

import java.util.List;

import com.eshwar.registration.RegisterModel;

public interface PresonDAOInterface {
	 public String  insertPerson(RegisterModel rm);
	 
	 public List<RegisterModel> getAllPersons();
	 //public List<RegisterModel> getUpdatePersons();

	 
	 public RegisterModel verify(String firstname,String password);
	 
	  boolean deleteUser(String firstname, String password);

	  public String updatePassword(String username, String password);

}
