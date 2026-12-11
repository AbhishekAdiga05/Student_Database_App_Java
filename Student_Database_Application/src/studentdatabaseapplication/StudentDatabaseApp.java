package studentdatabaseapplication;

import java.util.Scanner;

public class StudentDatabaseApp {

	public static void main(String[] args) {
		// Ask how many new Students we want to add
		Scanner sc = new Scanner(System.in);
		int numOfStudents;
		do {
			System.out.print("Enter number of new students to enroll: ");
			while (!sc.hasNextInt()) {
				System.out.print("Please enter a valid number: ");
				sc.next();
			}
			numOfStudents = sc.nextInt();
			sc.nextLine();
		} while (numOfStudents < 1);
		Student[] students = new Student[numOfStudents];
		
		// Create n number of new students
		for (int n  = 0; n < numOfStudents; n++) {
			System.out.println("\nAdding student " + (n + 1) + " of " + numOfStudents);
			students[n] = new Student(sc);
			students[n].enroll();
			students[n].payTuition();
	    }
		
		System.out.println("\nStudent Records");
		for (Student student : students) {
			System.out.println(student.toString());
		}

		System.out.print("\nSearch for a student by ID (or press Enter to exit): ");
		String searchID = sc.nextLine().trim();
		if (!searchID.isEmpty()) {
			boolean found = false;
			for (Student student : students) {
				if (student.getStudentID().equals(searchID)) {
					System.out.println("\nStudent found:");
					System.out.println(student.toString());
					found = true;
					break;
				}
			}
			if (!found) {
				System.out.println("No student found with ID: " + searchID);
			}
		}
	}

}
