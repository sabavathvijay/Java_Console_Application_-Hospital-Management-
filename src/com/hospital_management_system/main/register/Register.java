package com.hospital_management_system.main.register;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

import com.hospital_management_system.main.User;

public class Register {

// =========User1 Input Method ==================

	public static User input() {

		User user=null;
		
		String name,email,password;
		
		try {
		System.out.println("\nPlease Fill the Details :\n");

		Scanner sc = new Scanner(System.in);

		

		System.out.println("\nEnter your Name :");
		name = sc.nextLine();

		System.out.println("\nEnter your Email :");
		email = sc.next();
		sc.nextLine();

		System.out.println("\nEnter your Password :");
		password = sc.nextLine();


		if(email.contains("@gmail.com")) {

		user = new User(name,email, password);
		}else {
			throw new Exception("Email is Invalid  ");
		}

		}catch(Exception e) {
			
			System.err.println(e.getMessage());
			
		}
		
		return user;

	}

	// Serialization
//=============== The connectUser1File Method to save Object Collection in File using Serialization ========== 

	public static void connectUserFile(ArrayList<User> userList) {

		String userFilePath = "C:\\Users\\Admin\\Desktop\\DEV-Project\\JAVA_\\Java_Console_Applications\\users.txt";

		// Try-with-Resourse
		try (FileOutputStream userFile = new FileOutputStream(userFilePath)) {

			ObjectOutputStream obj = new ObjectOutputStream(userFile);

			obj.writeObject(userList);

			System.out.println("The Registered User Added Successfull..! ");

		} catch (Exception e) {

		}

	}

// ===========Register Method and Saving to File (Serializing) ==============

	public static void register() {

		System.out.println("Welcome to Registration ");

// Connecting to the User1s.txt file to store User1 credentials

//=========The Collection for Storing the User1s Objects ==============
		ArrayList<User> userList = new ArrayList<>();
		
		//================== Retrieving the Same ArrayList and Updating
		String path= "C:\\Users\\Admin\\Desktop\\DEV-Project\\JAVA_\\Java_Console_Applications\\users.txt";
		try(ObjectInputStream oIS = new ObjectInputStream(new FileInputStream(path) )){
			
			
			userList = (ArrayList<User>) oIS.readObject();
			
		}catch(Exception e) {
			
		}
		
		
		

//====== Directly Adding the User1's Inputs into the User1List ==========
		
		
		User newUser =input();  
		
		//Restricting Null into file
		if(newUser!=null) { 
			
		userList.add(newUser);
		}else {
			System.err.println("No Data to insert");
		}
		System.out.println("\n=======The User: =======\n");

//================ Iterating User1sList =====================

		Iterator it = userList.iterator();

		while (it.hasNext()) {

			User user = (User) it.next();
			try {

			System.out.println("Name : " + user.getName());
			
			System.out.println("Email : " + user.getEmail());
			System.out.println("Password : " + user.getPassword());
			System.out.println("============================\n");
			}
			catch(Exception e) {
				System.err.println(e.getMessage());
				
			}

		}

		connectUserFile(userList);

	}



public static void main(String args[]) {
	
	register();
}
}
