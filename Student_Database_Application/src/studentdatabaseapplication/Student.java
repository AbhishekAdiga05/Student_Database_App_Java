package studentdatabaseapplication;

import java.util.Scanner;

public class Student {
	private String firstName;
	private String lastName;
	private int gradeYear;
	private String studentID;
	private String courses = "";
	private int tuitionBalance = 0;
	private static int costOfCourse = 600;
	private static int id = 1000;
	private final Scanner sc;
	
	public Student(Scanner sc) {
		this.sc = sc;
		System.out.print("Enter Student First Name: ");
		this.firstName = sc.nextLine();
		
		System.out.print("Enter Student Last Name: ");
		this.lastName = sc.nextLine();
		
		do {
			System.out.print("1 - Matric\n2 - Intermediate\n3 - B.tech\n4 - M.tech\nEnter Student class level: ");
			while (!sc.hasNextInt()) {
				System.out.print("Please enter a number from 1 to 4: ");
				sc.next();
			}
			this.gradeYear = sc.nextInt();
			sc.nextLine();
		} while (gradeYear < 1 || gradeYear > 4);
		
		setStudentID();
	}
	
	//Generate an ID
	private void setStudentID() {
		// Grade Level + ID
		id++;
		this.studentID = gradeYear + "" + id;
		
	}
	
	public void enroll() {
		do {
			System.out.print("Enter Course to enroll (Q TO quit): ");
			String course = sc.nextLine().trim();
			if (course.equalsIgnoreCase("Q")) {
				break;
			}
			if (course.isEmpty()) {
				continue;
			}
			if (courses.toLowerCase().contains("\n  " + course.toLowerCase())) {
				System.out.println("This course is already enrolled.");
				continue;
			}
			courses = courses + "\n  " + course;
			tuitionBalance = tuitionBalance + costOfCourse;
		} while(1 != 0);
		
	}
	
	//View Balance
	public void viewBalance() {
		System.out.println("Your Balance is: $" + tuitionBalance);
		
	}
	
	//Pay Tuition
	public void payTuition() {
		viewBalance();
		if (tuitionBalance == 0) {
			System.out.println("No tuition payment is due.");
			return;
		}
		int payment;
		do {
			System.out.print("Enter your payment: ");
			while (!sc.hasNextInt()) {
				System.out.print("Please enter a valid payment amount: ");
				sc.next();
			}
			payment = sc.nextInt();
			sc.nextLine();
		} while (payment <= 0 || payment > tuitionBalance);
		tuitionBalance = tuitionBalance - payment;
		System.out.println("Thank you for your payment of $" + payment);
		viewBalance();
	}

	public String getStudentID() {
		return studentID;
	}

	public String getFullName() {
		return firstName + " " + lastName;
	}
	
	// Show Status
	public String toString() {
		return "Name: " + firstName + " " + lastName +
				"\nGrade Level: " + gradeYear + 
				"\nStudent ID: " + studentID +
				"\nCourses Enrolled: " + courses + 
				"\nBalance: $" + tuitionBalance;
	}
	
}
