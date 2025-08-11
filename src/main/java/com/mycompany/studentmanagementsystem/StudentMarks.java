/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.studentmanagementsystem;

import java.util.ArrayList;

/**
 *
 * @author Studio20-12
 */
public class StudentMarks{
    
    ArrayList<Student> students = new ArrayList<>();

    
    public void AddStudent(String name, int idNo, int age, double grade){ 
        Student student = new Student(name, idNo, age, grade);
        students.add(student);
       
    }
    
    public void removeStudent(String name,int idNo){
        for(int i = 0;i<students.size();i++){
            if(students.get(i).getName().equals(name) && students.get(i).getIdNo() == idNo ){
                students.remove(students.get(i));                
            }
        }        
        Display();
    }
    
    public void editingStudent(String name, int idNo){
        for(int i = 0;i<students.size();i++){
            if(students.get(i).getName().equals(name) && students.get(i).getIdNo() == idNo ){
                System.out.println(" Name ===" + students.get(i).getName());
                System.out.println(" Id   ===" + students.get(i).getIdNo());
            }
        }        
    }
    
    public double StudentAvg(){        
        double totAvag = 0.0;
        double totMarks = 0;
        int count = 0;
        for(int i = 0;i<students.size();i++){
            totMarks+= students.get(i).getGrade();
            count++;
        }
        totAvag = totMarks/count;
        return totAvag;
    }
    
    public void Display(){
        
        for(Student stud: students){
            System.out.println(" ");
            System.out.println(" ========== Student ========== " );
            System.out.println(" name  :" + stud.getName() );
            System.out.println(" ID    :" + stud.getIdNo());
            System.out.println(" Age   :" + stud.getAge());
            System.out.println(" Grade :" + stud.getGrade());
        }
    }
    
    
}
