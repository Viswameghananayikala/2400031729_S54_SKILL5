package com.spring.skill5;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

// ============================================================
// TASK 5b: Java Configuration class with
//          @Configuration and @ComponentScan
// ============================================================

@Configuration
@ComponentScan(basePackages = "com.spring.skill5")
public class AppConfig {
    // Spring will automatically scan and register
    // all @Component classes in the package
}
