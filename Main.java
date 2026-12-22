package studenttracker;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("=====STUDENT GRADE TRACKER=====");
		System.out.println("Welcome to Student Grade Tracker!");
		System.out.print("Enter number of students: ");
		int n = Integer.parseInt(sc.nextLine());
		while(n <=0) {
			System.out.println("Enter a valid number of student: ");
			n = Integer.parseInt(sc.nextLine());
		}
		//Subject names
		String[] subjects = {"java", "python", "SQL"};
		//Arrays to store student details 
	    String[] studentNames = new String[n];
		int[][] studentMarks = new int[n][3];
		int[] studentTotals = new int[n];
		double[] studentAverages = new double[n];
		int[] highestMarks = new int[n];
		int[] lowestMarks = new int[n];
		String[] studentGrades = new String[n];
		boolean[] studentResults = new boolean[n];
		//Class variables
		int classTotal = 0;
		int topperTotal = -1;
		String topperName = "";
		int classHighest = -1;
		int classLowest = 101;
		//Input student details 
		for(int i = 0; i < n; i++) {
			System.out.println("Student " +(i+1));
			do{
				System.out.print("Enter student name: ");
			    studentNames[i] = sc.nextLine().trim();
			    if(! studentNames[i].matches("[a-zA-Z][a-zA-Z .'-]*")){
			    	System.out.println("Invalid name! Please enter a valid name.");
			    }
			}while(! studentNames[i].matches("[a-zA-Z][a-zA-Z .'-]*"));
			
			int total = 0;
			boolean passed = true;
			//Input marks for three subjects
			for(int j = 0; j < 3; j++) {
				int marks;
				do {
					System.out.print("Enter marks in "       + subjects[j] + "(0-100): ");
					marks = Integer.parseInt(sc.nextLine());
					if(marks < 0 || marks > 100) {
						System.out.println("Invalid marks Try again.");
					}
				}while(marks < 0 || marks > 100);
				studentMarks[i][j] = marks;
				total += marks;
				if(marks <40) {
					passed = false;
				}
				//Find class highest and lowest marks
				if(marks > classHighest) {
					classHighest = marks;
				}
				if(marks < classLowest) {
					classLowest = marks;
				}
			}
			//Calculate individual highest and lowest
			highestMarks[i] = studentMarks[i][0];
			lowestMarks[i] = studentMarks[i][0];
			for(int j = 1; j < 3; j++) {
				if(studentMarks[i][j] > highestMarks[i]) {
					highestMarks[i] = studentMarks[i][j];
				}
				if(studentMarks[i][j] < lowestMarks[i]) {
					lowestMarks[i] = studentMarks[i][j];
				}
			}
			//Calculate total and average
			studentTotals[i] = total;
			studentAverages[i] = total / 3.0;
			studentResults[i] = passed;
			//Calculate grade
			double average = studentAverages[i];
			if(!passed) {
				studentGrades[i] = "F";
			}else if(average >= 90) {
				studentGrades[i] = "A";
			}
			else if(average >= 80) {
				studentGrades[i] = "B";
			}
			else if(average >= 70) {
				studentGrades[i] = "C";
			}
			else if(average >= 60) {
				studentGrades[i] = "D";
			}
			else {
				studentGrades[i] = "E";
			}
			//Calculate class total
			classTotal += total;
			//find class topper
			if(total > topperTotal) {
				topperTotal = total;
				topperName = studentNames[i];
			}
			//Display individual result
			System.out.println("-----Student Result-----");
			for(int j = 0; j < 3; j++) {
				System.out.println(subjects[j] + ":" + (studentMarks[i][j] >= 40 ?"Pass" : "Fail"));
			}
			System.out.println("Total Marks: " +total);
			System.out.printf("Average Marks: %.2f%n",            studentAverages[i]);
			System.out.println("Highest Marks: " + highestMarks[i]);
			System.out.println("Lowest Marks: " + lowestMarks[i]);
			System.out.println("Overall Result: "   + (passed ? "Pass": "Fail"));
			System.out.println("Grade: " + studentGrades[i]);
		}
		//Class summary
		System.out.println("=====CLASS SUMMARY=====");
		System.out.println("Number of Students: " + n);
		System.out.printf("Class Average: %.2f%n", classTotal / (n * 3.0));
		System.out.println("Class Total Marks: " + classTotal);
		System.out.println("Class Topper: " + topperName);
	    System.out.println("Topper Total Marks: " + topperTotal);
	    System.out.println("Class Highest Subject Marks: " + classHighest);
	    System.out.println("Class Lowest Subject Marks: " + classLowest);
	    //Display all students
	    System.out.println("====== ALL STUDEENTS REPORTS ======");
	    for(int i = 0; i < n; i++) {
	    	System.out.println("Student: " + studentNames[i]);
	    	System.out.println("Java: " + studentMarks[i][0]);
	    	System.out.println("python: " + studentMarks[i][1]);
	    	System.out.println("SQL: " + studentMarks[i][2]);
	    	
	    	System.out.println("Total: " + studentTotals[i]);
	    	System.out.printf("Average: %.2f%n", studentAverages[i]);
	    	System.out.println("Highest Marks: " + highestMarks[i]);
	    	System.out.println("Lowest Marks: " + lowestMarks[i]);
	    	System.out.println("Result: " + (studentResults[i] ? "Pass" : "Fail"));
	    	System.out.println("Grade: " + studentGrades[i]);
	    }
	    sc.close();
	}
	    			
}
		
		