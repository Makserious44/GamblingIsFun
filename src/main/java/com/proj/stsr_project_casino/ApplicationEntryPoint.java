package com.proj.stsr_project_casino;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan({"com.proj.stsr_project_casino.data.config", "com.proj.stsr_project_casino.web.config", "com.proj.stsr_project_casino.web.handling"})
public class ApplicationEntryPoint {
    public static void main(String[] args) {
        SpringApplication.run(ApplicationEntryPoint.class, args);
    }

}
