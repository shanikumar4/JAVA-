package com.student;

public class TestStudent {
	public static void main(String[] args) {
		Student s1= new Student("rohan", "AIML", 67, 20);
		System.out.println("The name of the student is "+ s1.name);
		RegularStudent rs= new RegularStudent("riya", "AI", 90,19,90, "H703");
		HostelStudent hs = new HostelStudent("Piya", "AI", 90,19,90, "H703", "ayra", 309);
		rs.displayInfo();
		rs.payFee();
		s1.PayFee();
		hs.payFee();
		s1.search(10);
		s1.search("riya", "AI");
		s1.search(10, "Riya");
		s1.search("Riya", "10");
	}

}
