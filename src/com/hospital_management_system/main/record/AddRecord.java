package com.hospital_management_system.main.record;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Scanner;

import com.hospital_management_system.main.MyRecord;

public class AddRecord {

	public static void myRecord() {

		ArrayList<MyRecord> recordList = new ArrayList<>();
//		ArrayList<MyRecord> recordList2 = new ArrayList<>();

		try (ObjectInputStream records = new ObjectInputStream(new FileInputStream(
				"C:\\Users\\Admin\\Desktop\\DEV-Project\\JAVA_\\Java_Console_Applications\\records.txt"));

		) {

			recordList = (ArrayList<MyRecord>) records.readObject();
		} catch (Exception e) {

			System.err.println(e.getMessage());
//			e.printStackTrace();
		}

		Scanner sc = new Scanner(System.in);

		// Taking Inputs
		System.out.println("Insert the Record : ");

		System.out.println("\nPlease Fill the Details :\n");

		System.out.println("\nEnter your ID :");
		int id = sc.nextInt();
		sc.nextLine();

		System.out.println("\nEnter your Name :");
		String name = sc.nextLine();

		System.out.println("\nEnter your Contact Number :");
		String contactNumber = sc.next();
		sc.nextLine();

		System.out.println("\nEnter your Category :");
		String catogery = sc.nextLine();

		System.out.println("\nEnter your Status :");
		String status = sc.nextLine();

		boolean exist = false;

		for (MyRecord record : recordList) {

			try {
				if (record == null) {
					throw new Exception("Null Empty File");
				}

				if (record.getId() == id) {
					System.out.println("Record Already Exist,\nDuplicates not allowed");
					exist = true;
					break;
				}

			} catch (Exception n) {
				System.err.println(n.getMessage());
			}

		}

		if (!exist) {

			MyRecord record = new MyRecord(id, name, contactNumber, catogery, status);

			recordList.add(record);

			try (ObjectOutputStream addRecord = new ObjectOutputStream(new FileOutputStream(
					"C:\\Users\\Admin\\Desktop\\DEV-Project\\JAVA_\\Java_Console_Applications\\records.txt"))) {
				addRecord.writeObject(recordList);

			} catch (Exception e) {

			}

			System.out.println("Thank you, \nYour Record Added Successfully..!");
		}

	}

	public static void main(String[] args) {

		myRecord();
	}

}
