package com.spring.skill5;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

// ============================================================
// TASK 5a: Main class - Load IoC container using XML config
// TASK 6:  Load Spring IoC container
// TASK 7:  Retrieve Student bean and print all details
// ============================================================

public class MainXML {

    public static void main(String[] args) {

        System.out.println("==========================================");
        System.out.println("  XML CONFIG - Spring @Autowired Demo");
        System.out.println("==========================================");

        // TASK 6: Load IoC container using XML
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        // TASK 7: Retrieve Student bean and print details
        Student student = context.getBean(Student.class);
        student.displayInfo();

        ((ClassPathXmlApplicationContext) context).close();
    }
}
