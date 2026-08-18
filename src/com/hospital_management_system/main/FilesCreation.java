package com.hospital_management_system.main;
import java.io.*;


public class FilesCreation {

	public static void main(String[] args) {
		
		
		// Files Path
		String users ="C:\\Users\\Admin\\Desktop\\DEV-Project\\JAVA_\\Java_Console_Applications\\users.txt";
		String records ="C:\\Users\\Admin\\Desktop\\DEV-Project\\JAVA_\\Java_Console_Applications\\records.txt";
		
		try(FileWriter usersFile= new FileWriter(users); 
				FileWriter recordsFile = new FileWriter(records)	){
			
			usersFile.write("This is User Data File for both Login and Register");
			recordsFile.write("This is Records Data File for storing the Records of the Users");
			
			System.out.println("Files created Successfully...!");
			
		}catch(Exception e) {
			
		}
		
		

	}

}
