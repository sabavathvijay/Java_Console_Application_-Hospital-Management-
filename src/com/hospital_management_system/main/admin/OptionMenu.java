package com.hospital_management_system.main.admin;

import java.util.Scanner;

import com.hospital_management_system.main.record.GetRecords;
import com.hospital_management_system.main.register.DisplayUser;

public class OptionMenu {
	
	
	public static void option() {
		
		

		boolean loop = true;
		Scanner sc = new Scanner(System.in);
		while (loop) {

				
			System.out.println("\t================= ");
			System.out.println("\t1. Add User "); // Done
			System.out.println("\t2. Add Record"); // Done
			System.out.println("\t3. Update User "); // Done
			System.out.println("\t4. Update Record "); // =====
			System.out.println("\t5. Delete User "); // Done
			System.out.println("\t6. Delete Record "); // =====
			System.out.println("\t7. View Users "); // Done
			System.out.println("\t8. View Records "); // Done
			System.out.println("\t================= ");
			System.err.println("0. EXIT");
			System.out.println("Choose the Operation, you want to perform..!\n");

			try {
			int	want = sc.nextInt();
				switch (want) {

				case 1:
					System.out.println(" Add User ");
//					addUser();
					break;
				case 2:
					System.out.println(" Add Record ");
//					addRecord();
					break;
				case 3:
					System.out.println(" Select any USER to Update ");
					DisplayUser.users();
					System.out.println(" Enter User Email :");
					
					String email = sc.next();
					
//					updateUser(email);
					break;
				case 4:
					System.out.println(" Update Record \n");
					GetRecords.view();
					System.out.println(" Enter Record's  ID : ");
					int id = sc.nextInt();
//					updateRecord(id);
					break;
				case 5:
					System.out.println(" Delete User ");
					System.out.println(" Select any USER to Delete :\n ");
					DisplayUser.users();
					System.out.println(" Enter User Email :");
//				
					String deleteEmail = sc.next();
//					deleteUser(deleteEmail);

					break;
				case 6:
					System.out.println(" Delete Record ");
					break;
				case 7:
					System.out.println("======= VIEW USERS =======\n");
//					viewUser();
					break;
				case 8:
					System.out.println(" View Records ");
//					viewRecord();
					break;
				case 0:
					System.out.println(" Exited...! ");
					loop = false;
					break;
					
				default:
						System.out.println("Invalid input");
						break;
			
				}

			} catch (Exception e) {
//			System.err.println(loop.getMessage());
				System.err.println("\nSelect AnyOne option..!\n");
				sc.nextLine();
			}
			
//			

		}
		sc.close();

	}


	public static void main(String[] args) {
		option();

	}

}
