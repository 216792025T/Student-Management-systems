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
public class Student {
    private String  name;
    private int     idNo;
    private int     age;
    private double  grades;   
    
    
    public Student(String name, int idNo, int age, double grade){
        this.name   = name;
        this.idNo   = idNo;
        this.age    = age;
        this.grades = grade;        
        
    }
    
    public Student(){
        
    }
            
    
    public void setName(String name){
         this.name = name;
    }
    
    public void setIdNo(int idNo){
         this.idNo = idNo;
    }
    
    public void setAge(int age){
         this.age = age;
    }
    
    public void setGrade(double grade){
         this.grades = grade;
    }
    
    public String getName(){
        return name;
    }
    
    public int getIdNo(){
        return idNo;
    }
    
    public int getAge(){
        return age ;
    }
    
    public double getGrade(){
        return grades;
    }
    
   
        
        
    
            
    
    
    
    
}
