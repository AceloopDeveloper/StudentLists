
package com.mycompany.studentlists;

import java.util.Scanner;

public class StudentLists {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        students allStudents[] = new students[3];

        for(int i = 0;i < allStudents.length;i++){
            System.out.println("Students number: " + (i+1));
            
        System.out.print("Enter First Name: ");
        String fname = input.nextLine();
        System.out.print("Enter Last Name: ");
        String lname = input.nextLine();
        System.out.print("Enter Year: ");
        String year = input.nextLine();
        System.out.print("Enter Course: ");
        String course = input.nextLine();
        System.out.print("Enter Section: ");
        String section = input.nextLine();
            
        allStudents[i] = new students(fname, lname, year, course, section);    
            
        } 
        for(students stud: allStudents){
            stud.record();
        }
        
        
    }
}

        
