package com.hospital_management_system.main.admin;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Scanner;

import com.hospital_management_system.main.User;

public class UpdateUser {
	
	private final static String USERS = "C:\\Users\\Admin\\Desktop\\DEV-Project\\JAVA_\\Java_Console_Applications\\users.txt";
	private final static String  RECORDS = "C:\\Users\\Admin\\Desktop\\DEV-Project\\JAVA_\\Java_Console_Applications\\users.txt";

	
	

	public static void updateUser(String email) {

		// User PAth
//		String path = "C:\\Users\\Admin\\Desktop\\DEV-Project\\JAVA_\\Java_Console_Applications\\users.txt";

		ArrayList<User> userList = new ArrayList<>();
		Scanner sc = new Scanner(System.in);
		// Deserialization

		try (ObjectInputStream users = new ObjectInputStream(new FileInputStream(USERS));) {

			// Saving into ArrayList (Retrieving)
			userList = (ArrayList<User>) users.readObject();

			for (User user : userList) {		

				if (user.email.equals(email)) {
					System.err.println("Your Updating email : " + email);

					System.out.println("\n=========\nUser's Old Data :" + user + "\n=========\n");

					boolean stop = true;
					while (stop) {

						System.out.println("Select to Update : ");
						System.out.println("1. User Name : ");
						System.out.println("2. User Email : ");
						System.out.println("3. User Password : ");
						System.out.println("4. To Confirm Finished...! : ");

						int option = sc.nextInt();

						switch (option) {

						case 1:
							System.out.println("Update User Name to : ");
							// Updating UserName
							user.setName(sc.next());
							break;
						case 2:
							System.out.println("Update User Email to : ");
							// Updating UserName
							user.setEmail(sc.next());
							break;
						case 3:
							System.out.println("Update User Password to : ");
							// Updating UserName
							user.setPassword(sc.next());
							break;

						case 4:
							System.out.println("Update Done");
							stop = false;
							break;
						default:
							System.out.println("Invalid option");

						}

					}

					System.out.println("\n=========\nUser's New Data :" + user + "\n=========\n");

					try (ObjectOutputStream updateUsers = new ObjectOutputStream(new FileOutputStream(USERS))) {

						updateUsers.writeObject(userList);

					} catch (Exception ex) {

					}

					break;
				}

			}

		} catch (Exception e) {

		}

	}


	public static void main(String[] args) {
		
		updateUser("vijay@gmail.com");

	}

}
