package studentgradecalculator;

import java.util.Scanner;
public class StudentGradeCalculator {
    
    // Method to display welcome message
        public static void greet() {
            System.out.println("Welcome to Student Grade Calculator!");
        }
        
     //Method to calculate final marks
        public static double calculateFinalMarks(double assignment, double exam){
            return(assignment * 0.4) + (exam * 0.6);
        }
        
     //Method to calculate grade
        public static String calculateGrade(double finalMarks){
            if(finalMarks >= 85){
                return  "A";
            }else if(finalMarks >= 70){
                return "B";
            }else if(finalMarks >= 55){
                return "C";
            }else if(finalMarks >= 40){
                return "D";
            }else{
                return "F";
            }
        }
        
        //method to calculate student status
        public static String calculateStatus(double finalMarks){
            if(finalMarks >= 40){
                return "PASS";
            }else{
                return "FAIL";
            }
        }
        
        //Method to performance message
        public static String getPerformanceMessage(String grade){
            if(grade.equals("A")){
                return "Excellent Performance!";
            }else if(grade.equals("B")) {
                return "Very Good Performance!";
            }else if (grade.equals("C")) {
                return "Good Performance!";
            }else if (grade.equals("D")) {
                return "Need Improvement!";
            }else {
                return "Failed! Better Luck Next Time!";
            }
        }
        
        //Method to display
        public static void displayStudentDetails(String name, double assignment, double exam, double finalMarks, String grade, String status, String message){
            System.out.println("\nStudent Details\n---------------------------");
            System.out.println("Name : " + name);
            System.out.println("Assignment Marks : " + assignment);
            System.out.println("Examination Marks : " + exam);
            System.out.printf("Final Marks : %.2f%n", finalMarks);
            System.out.println("Grade : " + grade);
            System.out.println("Status : " + status);
            System.out.println("Performance : " + message + "\n");
        }
        
        //Method to search for a student
        public static int searchStudent(String[] studentNames, int savedCount, String searchName){
            for(int i=0; i<savedCount; i++){
                if(studentNames[i].equalsIgnoreCase(searchName)){
                    return i;
                }
            }
            return -1;
        }
        
        // Method to sort students by final marks
    public static void sortStudents(
        String[] studentNames,
        double[] finalMarksArray,
        String[] grades,
        String[] statuses,
        int savedCount) {

    for (int i = 0; i < savedCount - 1; i++) {
        for (int j = 0; j < savedCount - i - 1; j++) {

            if (finalMarksArray[j] < finalMarksArray[j + 1]) {

                double tempMark = finalMarksArray[j];
                finalMarksArray[j] = finalMarksArray[j + 1];
                finalMarksArray[j + 1] = tempMark;

                String tempName = studentNames[j];
                studentNames[j] = studentNames[j + 1];
                studentNames[j + 1] = tempName;

                String tempGrade = grades[j];
                grades[j] = grades[j + 1];
                grades[j + 1] = tempGrade;

                String tempStatus = statuses[j];
                statuses[j] = statuses[j + 1];
                statuses[j + 1] = tempStatus;
            }
        }
    }
}
        
        
        
        
    public static void main(String[] args) {
        
        // Variables to store student results
        String grade;
        String status;
        String message;
        double assignment;
        double exam;
        
        // Variables for class performance summary
        int passCount = 0;
        int failCount = 0;
        int validStudents = 0;
        
        double totalMarks = 0;
        double average = 0;
        double highestMark = 0;
        int savedCount = 0;
       
        // Create Scanner object to get user input
        Scanner sc = new Scanner(System.in);
        
        greet();
        
        // Get the total number of students
        System.out.println("How many students ?");
        int count = sc.nextInt();
        sc.nextLine();
        
        // Validate the number of students
        if (count <= 0) {
            System.out.println("Invalid number of students!");
            sc.close();
            return;
        }
        
        // Create arrays to store student results
        String[] studentNames = new String[count];
        double[] finalMarksArray = new double[count];
        String[] grades = new String[count];
        String[] statuses = new String[count];

        //Repeat the process for each student
        for(int i =1; i <= count; i++){
            System.out.println("STUDENT : " + i);
        
        // Get student name    
        System.out.println("Enter Student Name : ");
        String name = sc.nextLine();
        
        // Get assignment marks and validate input type
        System.out.println("Enter Assignment Marks : ");
        
        if(sc.hasNextDouble() ){
            assignment = sc.nextDouble();
        }else{
            System.out.println("Invalid Assignment Marks input! Please enter a number.");
            sc.close();
            return;
        }
        
        // Get examination marks and validate input type
        System.out.println("Enter Examination Marks : ");
        
        if(sc.hasNextDouble() ){
            exam = sc.nextDouble();
            sc.nextLine();
        }else{
            System.out.println("Invalid Examination Marks input! Please enter a number.");
            sc.close();
            return;
        }
        
        // Check whether both marks are between 0 and 100
        if(assignment < 0 || assignment > 100 || exam < 0 || exam > 100){
            System.out.println("Invalid Marks! Enter Marks between 0 and 100.");
        }else{
            // Calculate final marks using 40% assignment and 60% examination
            double finalMarks = calculateFinalMarks(assignment, exam);
            
            // Count students with valid marks
            validStudents++;
            
            // Add final marks to the class total
            totalMarks += finalMarks;
            
            // Find the highest final mark
            if(finalMarks > highestMark){
                highestMark = finalMarks;
            }       
          
             // Determine PASS or FAIL status
            status = calculateStatus(finalMarks);
            if(status.equals("PASS")){
                passCount++;
            }else{
                failCount++;
            }
        
            // Determine grade and performance message
            grade = calculateGrade(finalMarks);
            message = getPerformanceMessage(grade);
            
            //Store student details in array
            studentNames[savedCount] = name;
            finalMarksArray[savedCount] = finalMarks;
            grades[savedCount] = grade;
            statuses[savedCount] = status;
            
            savedCount++;
        
            // Display individual student results
            displayStudentDetails(name, assignment, exam, finalMarks, grade, status, message);
        
        }
       }
            // Calculate class average using valid student records only
            if (validStudents > 0) {
                average = totalMarks / validStudents;
            }

            // Display overall class performance summary
            System.out.println("\n========== CLASS SUMMARY ==========");
            System.out.println("Total Students: " + count);
            System.out.println("Valid Students: " + validStudents);
            System.out.println("Passed Students: " + passCount);
            System.out.println("Failed Students: " + failCount);

            if (validStudents > 0) {
                System.out.printf("Class Average: %.2f%n", average);
                System.out.printf("Highest Final Mark: %.2f%n", highestMark);
            } else {
                System.out.println("No valid student results available.");
            }
            
            // Search for a student
            System.out.println("\n========== STUDENT SEARCH ==========");
            System.out.print("Enter student name to search: ");
            String searchName = sc.nextLine();
            
            // Search student details in the arrays
            int searchIndex = searchStudent(studentNames, savedCount, searchName);

            if (searchIndex != -1) {
                System.out.println("\nStudent Found!");
                System.out.println("---------------------------");
                System.out.println("Name: " + studentNames[searchIndex]);
                System.out.printf("Final Marks: %.2f%n", finalMarksArray[searchIndex]);
                System.out.println("Grade: " + grades[searchIndex]);
                System.out.println("Status: " + statuses[searchIndex]);
                System.out.println("Performance: " + getPerformanceMessage(grades[searchIndex]));
            } else {
                System.out.println("Student not found!");
            }
        
        // Sort students by final marks (descending order)
        sortStudents(studentNames, finalMarksArray, grades, statuses, savedCount);
        
        // Display students in descending order
        System.out.println("\n========== SORTED STUDENT RESULTS ==========");

        for (int i = 0; i < savedCount; i++) {
            System.out.println("\nStudent: " + studentNames[i]);
            System.out.printf("Final Marks: %.2f%n", finalMarksArray[i]);
            System.out.println("Grade: " + grades[i]);
            System.out.println("Status: " + statuses[i]);
        }
        
            // Close Scanner
            sc.close();
        }
}
