package com.hospital_management_system.main.login;
import com.hospital_management_system.main.record.AddRecord;


import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;

import com.hospital_management_system.main.User2;
import com.hospital_management_system.main.User;
import com.hospital_management_system.main.record.*;

public class Login {
	
	// User Verification Method 
	public static boolean verifyUser(User check) {
		
		String userFilePath = "C:\\Users\\Admin\\Desktop\\DEV-Project\\JAVA_\\Java_Console_Applications\\users.txt";

		ArrayList<User> usersList = new ArrayList<>(); 
		try(ObjectInputStream users = new ObjectInputStream(new FileInputStream(userFilePath))){
			
			usersList=(ArrayList<User>) users.readObject();
			 
			boolean search =true;
			
			 
			while(search) {
			for(User user: usersList) {
				
				if(user.email.equals(check.email) && user.password.equals(check.password)) {
					
					
					return true;
				}
				
		
				
			}
			
			search=false;
			System.err.println(" Sorry User doestn't Exist..!");
			
			}
			
			
		}catch(Exception e) {
			
		}
		
		
		
		return false;
	}

	
	
	// Add Record method
	public static void addRecord() {

		//From record Package
		AddRecord.myRecord();
		
	}

//Main method 
	public static void main(String[] args) {

		
		addRecord();
	}

}
