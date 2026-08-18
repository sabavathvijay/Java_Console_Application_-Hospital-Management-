package com.hospital_management_system.main.admin;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Scanner;

import com.hospital_management_system.main.register.DisplayUser;
import com.hospital_management_system.main.register.Register;
import com.hospital_management_system.main.MyRecord;
import com.hospital_management_system.main.User;
import com.hospital_management_system.main.record.*;

public class Admin {
	
	//============  Files  PATH ============
	private final static String USERS = "C:\\Users\\Admin\\Desktop\\DEV-Project\\JAVA_\\Java_Console_Applications\\users.txt";
	private final static String  RECORDS = "C:\\Users\\Admin\\Desktop\\DEV-Project\\JAVA_\\Java_Console_Applications\\records.txt";


// 1. Add User
	// ====================================================
	public static void addUser() {

		Register.register();
	}

// 2. Add Record
	// =========================================================

	public static void addRecord() {

		AddRecord.myRecord();
	}

// 3. Update User
     //=========================================================
	public static void updateUser(String email) {
		
		UpdateUser.updateUser(email);

		
	}

	
	
// Update Record
     //============================================

	public static void updateRecord(int id) {
		UpdateRecord.updateRecord(id);
		
	}	
	

// Delete User
	// =========================================
	public static void deleteUser(String email) {
		DeleteUser.deleteUser(email);
	}
	// Delete Record
	
	public static void deleteRecord(int id) {
		
		DeleteRecord.deleteRecord(id);
	}

// 7. View Users
	// =============================================

	public static void viewUser() {

		DisplayUser.users();
	}

// 8. View Records
	// =============================================

	public static void viewRecord() {

		GetRecords.view();
	}

// Admin Operation Options

	public static void option() {

		boolean loop = true;
		Scanner sc = new Scanner(System.in);

//		System.out.println("Choose the Operation, you want to perform..!\n");
		
		while (loop) {

			System.out.println("\t================= ");
			System.out.println("\t1. Add User "); // Done
			System.out.println("\t2. Add Record"); // Done
			System.out.println("\t3. Update User "); // Done
			System.out.println("\t4. Update Record "); // Done
			System.out.println("\t5. Delete User "); // Done
			System.out.println("\t6. Delete Record "); // =====
			System.out.println("\t7. View Users "); // Done
			System.out.println("\t8. View Records "); // Done
			System.out.println("\t================= ");
			System.err.println("0. EXIT");
			System.out.println("Choose the Operation, you want to perform..!\n");

			try {
				int want = sc.nextInt();
				switch (want) {

				case 1:
					System.out.println(" Add User ");
					addUser();
					break;
				case 2:
					System.out.println(" Add Record ");
					addRecord();
					break;
				case 3:
					System.out.println(" Select any USER to Update ");
					DisplayUser.users();
					System.out.println(" Enter User Email :");
					String email = sc.next();
					updateUser(email);
					break;
				case 4:
					System.out.println(" Update Record \n");
					GetRecords.view();
					System.out.println(" Enter Record's  ID : ");
					int id = sc.nextInt();
					updateRecord(id);
					break;
				case 5:
					System.out.println(" Delete User ");
					System.out.println(" Select any USER to Delete :\n ");
					DisplayUser.users();
					System.out.println(" Enter User Email :");
					String deleteEmail = sc.next();
					deleteUser(deleteEmail);

					break;
				case 6:
					System.out.println(" Delete Record ");
					GetRecords.view();
					System.out.println(" Enter ID : ");
					int deleteId = sc.nextInt();

					DeleteRecord.deleteRecord(deleteId);
					break;
				case 7:
					System.out.println("======= VIEW USERS =======\n");
					viewUser();
					break;
				case 8:
					System.out.println(" View Records ");
					viewRecord();
					break;
				case 0:
					System.out.println(" Exited...! ");
					loop = false;
					break;

			
				}

			} catch (Exception e) {
				
			System.err.println("\nSelect AnyOne option..!\n");
				sc.nextLine();
			}
			
			

		}

	}

	// The Admin Operations
	public static void main(String[] args) {

		option();

	}

}
