package com.hospital_management_system.main.admin;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

import com.hospital_management_system.main.User;

public class DeleteUser {
	
	private final static String USERS = "C:\\Users\\Admin\\Desktop\\DEV-Project\\JAVA_\\Java_Console_Applications\\users.txt";

	
	
	
	public static void deleteUser(String email) {

//		String path = "C:\\Users\\Admin\\Desktop\\DEV-Project\\JAVA_\\Java_Console_Applications\\users.txt";

		ArrayList<User> userList = new ArrayList<>();

		try (ObjectInputStream users = new ObjectInputStream(new FileInputStream(USERS))) {

			userList = (ArrayList<User>) users.readObject();

			boolean found= false;
			for (User user : userList) {

				if (user.email.equals(email)) {
					userList.remove(user);
					System.err.println("User Deleted successfully..!");
					found=true;
					break;
				}
			}

			if(!found) {
				System.err.println("User not Found...!");
			}
			try (ObjectOutputStream updateUsers = new ObjectOutputStream(new FileOutputStream(USERS))) {

				updateUsers.writeObject(userList);

			} catch (Exception e) {

			}

		} catch (Exception e) {

		}

	}


	public static void main(String[] args) {
		deleteUser("kiran@gmail.com");
		

	}

}
