package com.cmower.hello.boot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * Main application class for the Hello Spring Boot application.
 */
@SpringBootApplication
@ComponentScan(basePackages = "com.cmower.hello")
public class HelloSpringBootApplication {

    /**
     * Main entry point for the Hello Spring Boot application.
     *
     * @param args command line arguments
     */
    public static void main(final String[] args) {
        SpringApplication.run(HelloSpringBootApplication.class, args);
    }

}
