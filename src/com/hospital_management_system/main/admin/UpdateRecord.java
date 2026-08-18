package com.hospital_management_system.main.admin;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Scanner;

//import com.hospital_management_system.main.*;

import com.hospital_management_system.main.*;

public class UpdateRecord {

//	private final static String USERS = "C:\\Users\\Admin\\Desktop\\DEV-Project\\JAVA_\\Java_Console_Applications\\users.txt";
	private final static String RECORDS = "C:\\Users\\Admin\\Desktop\\DEV-Project\\JAVA_\\Java_Console_Applications\\records.txt";

	public static void updateRecord(int id) {

		Scanner sc = new Scanner(System.in);

		ArrayList<MyRecord> recordList = new ArrayList<>();

		try (ObjectInputStream records = new ObjectInputStream(new FileInputStream(RECORDS));) {

			recordList = (ArrayList<MyRecord>) records.readObject();

			boolean found = false;
			for (MyRecord record : recordList) {

				if (record.getId() == id) {
					found=true;

					boolean repeat = true; 
					while (repeat) {

						System.out.println("What do you want to Update :");
						System.out.println("1.Update  ID :");
						System.out.println("2. Update  Name :");
						System.out.println("3. Update Contact Number :");
						System.out.println("4. Update Category :");
						System.out.println("5. Update Status : ");
						System.out.println("6. Update finished : \n");

						try {
							int option = sc.nextInt();

							switch (option) {

							case 1:
								System.out.println(" Updating Record's ID :");

								int updateId = sc.nextInt();
								record.setId(updateId);

								break;
							case 2:
								System.out.println(" Updating Name in Record :");
								String updateName = sc.next();
								record.setName(updateName);

								break;
							case 3:
								System.out.println(" Updating Contact Number in  Record :");
								String updateNumber = sc.next();
								record.setContactNumber(updateNumber);

								break;
							case 4:
								System.out.println(" Updating the Category of the Record :");
								String updateCategory = sc.next();
								record.setCategory(updateCategory);

								break;
							case 5:
								System.out.println(" Updating the Status of the Record :");
								String updateStatus = sc.next();
								record.setStatus(updateStatus);

								break;
							case 6:
								System.out.println(" Update Finish :");
								repeat = false;
								break;

							}

						} catch (Exception e) {
							sc.nextLine();
						}

					}

				}

			

			}
			
			if(!found) {
				System.err.println("Record Not Found...!");
			}
			
			try (ObjectOutputStream updateRecord = new ObjectOutputStream(new FileOutputStream(RECORDS))) {

				updateRecord.writeObject(recordList);
//				System.out.println("Record Updated");

			} catch (Exception e) {

//				System.err.println(e.getMessage());
				e.printStackTrace();

			}		

		} catch (Exception e) {

			System.err.println(e.getMessage());

		}

	}

	public static void main(String[] args) {

		updateRecord(8);
		System.out.println("Update Records..!");

	}

}
