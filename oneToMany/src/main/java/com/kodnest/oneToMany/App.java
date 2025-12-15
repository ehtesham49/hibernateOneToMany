package com.kodnest.oneToMany;

import java.util.ArrayList;
import java.util.List;
import org.hibernate.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {
       Course course1 = new Course("Java"); 
       Course course2 = new Course("SQL");
       Course course3 = new Course("DSA");
       
       List<Course> courseList = new ArrayList<Course>();
       
       KodnestStudent kodnestStudent = new KodnestStudent("Smith","smith@kkod.com","9988877736");
       
      
       course1.setKodnestStudent(kodnestStudent);
       course2.setKodnestStudent(kodnestStudent);
       course3.setKodnestStudent(kodnestStudent);
       
       courseList.add(course1);
       courseList.add(course2);
       courseList.add(course3);
       
       kodnestStudent.setCourses(courseList);
       
       
       // hibernate steps
       
       SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
       
       Session session = factory.openSession();
       
       Transaction transaction = session.beginTransaction();
       
       session.persist(kodnestStudent);
       
       transaction.commit();
       session.close();
       factory.close();
       
    }
}
