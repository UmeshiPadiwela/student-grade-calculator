/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package studentgradecalculator;

/**
 *
 * @author sandu
 */
import java.util.Scanner;
public class StudentGradeCalculator {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Student Grade Calculator !");
        
        System.out.println("Enter Student Name : ");
        String name = sc.next();
        
        System.out.println("Enter Assignment Marks : ");
        double assignment = sc.nextDouble();
        
        System.out.println("Enter Examination Marks : ");
        double exam = sc.nextDouble();
        
        System.out.println("\nStudent Details");
        System.out.println("Name : " + name);
        System.out.println("Assignment Marks : " + assignment);
        System.out.println("Examination : " + exam);
        
    }
    
}
