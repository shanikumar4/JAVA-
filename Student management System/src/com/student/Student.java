package com.student;

public class Student {
    String name;
	String Department;
	int RollNO;
	int Age;

static String CollegeName = "KIET"; //statics ki only one copy banti hai;

public  Student(String name,String Department, int RollNO, int Age) {
	this.name = name;
	this.Department=Department;
	this.RollNO = RollNO;
	this.Age = Age;
}
public Student() {
	this.name= null;
	this.Department= null;
	this.RollNO = 0;
	this.Age= 0;
}

public void search(int RollNO) {
	System.out.println("Searching by RollNO "+ RollNO);
}
	
public void search(String name, String Department) {
	System.out.println("Searching by Name "+ name +" and department "+Department);
}
	
public void search(int RollNO, String name) {
	System.out.println("Searching by RollNO "+ RollNO+ " and name "+ name);
}
	
public void search(String name, int RollNO) {
	System.out.println("Searching by name "+ RollNO + " and RollNO "+ RollNO);
}
	
public void studying(int No_of_hours) {
	System.out.println("The student" + name +"is studing for"+ No_of_hours);
	
}

public void readAndwrite() {
	System.out.println("the student can read ad write");
}
public void displayInfo() {
	System.out.println("Student name is " + name + ", age is "+ Age+ ", RollNo is " +RollNO+ ", and Departmnt is "+ Department);
}

public void PayFee() {
	System.out.println("The studen " +name +" paid the tution feee");
}




}