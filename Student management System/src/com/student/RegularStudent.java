package com.student;

public class RegularStudent extends Student {
	int attendence_per;
	String class_room;
	public RegularStudent(String Name, String Department, int RollNo, int Age, int attendence_per, String class_room) {
		super(Name, Department,RollNo, Age );
		this.attendence_per= attendence_per;
		this.class_room = class_room;
	}
	public RegularStudent() {
		
	}
		public void payFee() {
			System.out.println("the student " + name + " paid the tution fee +Library fee + lab fee");
	}
}
