package com.hospital_management_system.main.record;

import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;

import com.hospital_management_system.main.MyRecord;

public class GetRecords {

	public static void view() {
ArrayList<MyRecord> recordList= new ArrayList<>();
		
		try(	ObjectInputStream records = new ObjectInputStream(new FileInputStream(
				"C:\\Users\\Admin\\Desktop\\DEV-Project\\JAVA_\\Java_Console_Applications\\records.txt"));
		){
		
		// Deserialization

		recordList =  (ArrayList<MyRecord>) records.readObject();
		
		for(MyRecord record :recordList) {
			
			System.out.println(record.toString());
			
		}
		
		
		 
	}catch(Exception x) {
		
		x.printStackTrace();
		
	}
		

	}
	
	
	public static void main(String[] args) {
		
		view();
	}

}
