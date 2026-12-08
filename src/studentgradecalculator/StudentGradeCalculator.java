package studentgradecalculator;

import java.util.Scanner;
public class StudentGradeCalculator {
    public static void main(String[] args) {
        String grade;
        String status;
        
        // Updated version 
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Student Grade Calculator !v2.0!");
        
        System.out.println("Enter Student Name : ");
        String name = sc.nextLine();
        
        System.out.println("Enter Assignment Marks : ");
        double assignment = sc.nextDouble();
        
        System.out.println("Enter Examination Marks : ");
        double exam = sc.nextDouble();
        
        if(assignment < 0 || assignment > 100 || exam < 0 || exam > 100){
            System.out.println("Invalid Marks! Enter Marks between 0 and 100.");
        }else{
            double finalMarks = (assignment * 0.4) + (exam * 0.6);
          
        if(finalMarks >= 40){
            status = "PASS";
        }else{
            status = "FAIL";
        }
        
        if(finalMarks >= 85){
            grade = "A";
        }else if(finalMarks >= 70){
            grade = "B";
        }else if(finalMarks >= 55){
            grade = "C";
        }else if(finalMarks >= 40){
            grade ="D";
        }else{
            grade = "F";
        }
        
        System.out.println("\nStudent Details\n---------------------------");
        System.out.println("Name : " + name);
        System.out.println("Assignment Marks : " + assignment);
        System.out.println("Examination Marks : " + exam);
        System.out.printf("Final Marks : %.2f%n", finalMarks);
        System.out.println("Grade : " + grade);
        System.out.println("Status : " + status);
    }
    }
    
}
