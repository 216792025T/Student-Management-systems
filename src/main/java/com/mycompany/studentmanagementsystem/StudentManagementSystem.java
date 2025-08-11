/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.studentmanagementsystem;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Studio20-12
 */
public class StudentManagementSystem {

    public static void main(String[] args) {
        Scanner scanner =  new Scanner(System.in); 
        String userInput ;
        String studName;
        int    studIdNo;
        int    studAge;
        double studGrade;
       
       StudentMarks studM = new StudentMarks();   
       
       
       
       do{           
            System.out.println("1. Add a Student");
            System.out.println("2. Remove a Student");
            System.out.println("3. Editing student");
            System.out.println("4. Calculate Student Avarage");
            System.out.println("5. Display Student");
            System.out.println("6. Exist the program");
            System.out.println("Select 1 any of the above number :");
            userInput = scanner.nextLine();
            
            System.out.println(""); 
            
            switch(Integer.parseInt(userInput)){
                case 1:
                    System.out.println("Enter Student name :");
                    studName = scanner.nextLine();
                    System.out.println("Enter Student ID Number :");
                    studIdNo = Integer.parseInt(scanner.nextLine()) ;
                    System.out.println("Enter Student Age :");
                    studAge = Integer.parseInt(scanner.nextLine()) ;
                    System.out.println("Enter Student Grade over 100% :");
                    studGrade = Double.parseDouble(scanner.nextLine()) ;
                    studM.AddStudent(studName, studIdNo, studAge, studGrade);
                    break;                    
                case 2:
                    System.out.println("Enter Student name :");
                    studName = scanner.nextLine();
                    System.out.println("Enter Student ID Number :");
                    studIdNo = Integer.parseInt(scanner.nextLine()) ;
                    studM.removeStudent(studName, studIdNo);
                    break;
                case 3:
                    System.out.println("Enter Student name :");
                    studName = scanner.nextLine();
                    System.out.println("Enter Student ID Number :");
                    studIdNo = Integer.parseInt(scanner.nextLine()) ;
                    studM.editingStudent(studName, studIdNo);
                    studM.Display();
                    break;                    
                case 4:
                    System.out.println(" Student Average :" + studM.StudentAvg() + " %");
                    break;    
                case 5:
                    System.out.println(" ======= All Student ======= ");
                    studM.Display();                    
                    break; 
                case 6: 
                    System.out.println(" ============== List of Student ============== ");
                    studM.Display();
            }
       
       }while(Integer.parseInt(userInput) != 6);
           
}
}