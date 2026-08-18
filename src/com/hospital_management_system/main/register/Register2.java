package com.hospital_management_system.main.register;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

import com.hospital_management_system.main.User2;

public class Register2 {

// =========User Input Method ==================

	public static User2 input() {

		System.out.println("\nPlease Fill the Details :\n");

		Scanner sc = new Scanner(System.in);

		System.out.println("\nEnter your ID :");
		int id = sc.nextInt();
		sc.nextLine();

		System.out.println("\nEnter your Name :");
		String name = sc.nextLine();

		System.out.println("\nEnter your Contact Number :");
		String contactNumber = sc.next();
		sc.nextLine();

		System.out.println("\nEnter your Chategory :");
		String catogery = sc.nextLine();

		System.out.println("\nEnter your Status :");
		String status = sc.nextLine();

		User2 user = new User2(id, name, contactNumber, catogery, status);

		return user;

	}

	// Serialization
//=============== The connectUserFile Method to save Object Collection in File using Serialization ========== 

	public static void connectUserFile(ArrayList<User2> userList) {

		String userFilePath = "C:\\Users\\Admin\\Desktop\\DEV-Project\\JAVA_\\Java_Console_Applications\\users.txt";

		// Try-with-Resourse
		try (FileOutputStream userFile = new FileOutputStream(userFilePath,true)) {

			ObjectOutputStream obj = new ObjectOutputStream(userFile);

			obj.writeObject(userList);

			System.out.println("The Registered Users Added Successfull..! ");

		} catch (Exception e) {

		}

	}

// ===========Register Method and Saving to File (Serializing) ==============

	public static void register() {

		System.out.println("Welcome to Registration ");

// Connecting to the Users.txt file to store user credentials

//=========The Collection for Storing the Users Objects ==============
		ArrayList<User2> userList = new ArrayList<>();

//====== Directly Adding the User's Inputs into the UserList ==========
		userList.add(input());
		System.out.println("\n=======The Users: =======\n");

//================ Iterating UsersList =====================

		Iterator it = userList.iterator();

		while (it.hasNext()) {

			User2 user = (User2) it.next();

			System.out.println("Id : " + user.getId());
			System.out.println("Name : " + user.getName());
			System.out.println("ContactNumber: " + user.getContactNumber());
			System.out.println("Category : " + user.getCategory());
			System.out.println("Status : " + user.getStatus());
			System.out.println("============================\n");

		}

		connectUserFile(userList);

	}

}
