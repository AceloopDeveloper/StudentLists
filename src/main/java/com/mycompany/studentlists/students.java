
package com.mycompany.studentlists;

public class students {
    
    String fname, lname, year, course, section;
    
    
    students(String fname, String lname, String year, String course, String section){
        this.fname = fname;
        this.lname = lname;
        this.year = year;
        this.course = course;
        this.section = section;
    }
    void record(){
        System.out.println("\nFirst Name  : " + fname);
        System.out.println("Last Name   : " + lname);
        System.out.println("Year        : " + year);
        System.out.println("Course      : " + course);
        System.out.println("Section     : " + section);
        
        
        
        
        
    }
    
    

}
    
