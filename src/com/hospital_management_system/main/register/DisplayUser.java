package com.hospital_management_system.main.register;

import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Iterator;

import com.hospital_management_system.main.User;
import com.hospital_management_system.main.User2;

public class DisplayUser {
	
	
	
	public static void users() {
		
	//Deserialization
		
		String userFilePath = "C:\\Users\\Admin\\Desktop\\DEV-Project\\JAVA_\\Java_Console_Applications\\users.txt";

	try(FileInputStream userFile = new FileInputStream(userFilePath);
			ObjectInputStream obj = new ObjectInputStream(userFile);){
		
		//Object-Stream
		
		
		
		
		ArrayList<User> users = (ArrayList<User>) obj.readObject();
		
		Iterator<User> it = users.iterator();
		
		
//		while(it.hasNext())
					
		int count=0;
		
		if(users!=null) {
		for(User user:users){
			
//			User user = (User) it.next();
			try {
				
				if(user==null ) {
					
					throw new Exception(++count+" NO Details, User with NULL value.!\n");
				}
				
		
			System.out.println("Name : " + user.getName());
			System.out.println("Email : " + user.getEmail());
			System.out.println("Password : " + user.getPassword());
		
			System.out.println("============================\n");
			}catch(Exception e) {
				System.out.println(e.getMessage());
			}
		}
		
		
		System.out.println("These are all Users ..!\n");
		
		}
	}catch(Exception e) {
		
//		System.out.print(e);
		e.printStackTrace();
		
	}
		
	
	System.out.println("======  Deserialization Done ==========");
	}
	
	
	

	public static void main(String[] args) {
		
		users();
	

	}

}
