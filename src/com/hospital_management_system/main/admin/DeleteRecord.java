package com.hospital_management_system.main.admin;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

import com.hospital_management_system.main.MyRecord;
import com.hospital_management_system.main.User;

public class DeleteRecord {

	private final static String RECORDS = "C:\\Users\\Admin\\Desktop\\DEV-Project\\JAVA_\\Java_Console_Applications\\records.txt";

	
	
	public static void deleteRecord(int id) {

//		String path = "C:\\Users\\Admin\\Desktop\\DEV-Project\\JAVA_\\Java_Console_Applications\\users.txt";

		ArrayList<MyRecord> userList = new ArrayList<>();

		try (ObjectInputStream users = new ObjectInputStream(new FileInputStream(RECORDS))) {

			userList = (ArrayList<MyRecord>) users.readObject();

			boolean found= false;
			for (MyRecord record : userList) {

				if (record.getId()==id) {
					userList.remove(record);
					System.err.println("User Deleted successfully..!");
					found=true;
					break;
				}
			}

			if(!found) {
				System.err.println("Record not Found...!");
			}
			try (ObjectOutputStream updateUsers = new ObjectOutputStream(new FileOutputStream(RECORDS))) {

				updateUsers.writeObject(userList);

			} catch (Exception e) {

			}

		} catch (Exception e) {

		}

	}

	
	
	
	
	public static void main(String[] args) {
	
		deleteRecord(8);

	}

}
