package com.hospital_management_system.main;

import java.io.Serializable;

public class MyRecord implements Serializable {

	//	- ID- Name- Contact Number- Category- Status
	
	int id;
	private String name;
	private String ContactNumber;
	private String category;
	private String status;
	public MyRecord(int id, String name, String contactNumber, String category, String status) {
		super();
		this.id = id;
		this.name = name;
		ContactNumber = contactNumber;
		this.category = category;
		this.status = status;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getContactNumber() {
		return ContactNumber;
	}
	public void setContactNumber(String contactNumber) {
		ContactNumber = contactNumber;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	@Override
	public String toString() {
		return "===RECORD=== \nid=" + id + ",\nname : " + name + ",\nContactNumber : " + ContactNumber + ",\ncategory : " + category
				+ ",\nstatus : " + status + "\n\n============\n";
	}
	
	
	
	
	

}
