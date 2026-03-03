package com.spring.skill5;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

// ============================================================
// TASK 5b: Main class - Load IoC container using Annotation config
// TASK 6:  Load Spring IoC container
// TASK 7:  Retrieve Student bean and print all details
// ============================================================

public class MainAnnotation {

    public static void main(String[] args) {

        System.out.println("==========================================");
        System.out.println(" ANNOTATION CONFIG - Spring @Autowired Demo");
        System.out.println("==========================================");

        // TASK 6: Load IoC container using Annotation config
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // TASK 7: Retrieve Student bean and print all details
        Student student = context.getBean(Student.class);
        student.displayInfo();

        ((AnnotationConfigApplicationContext) context).close();
    }
}
