package com.hr.application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@ComponentScan(basePackages = {
        "com.hr.employee",
        "com.hr.persistence",
        "com.hr.auth",
        "com.hr.attendance",
        "com.hr.leave",
})
@EnableJpaRepositories(basePackages = {"com.hr.persistence.repository"})
@EntityScan(basePackages = {"com.hr.persistence.entity"})
@RestController
public class Application {
  public static void main(String[] args) {
    SpringApplication.run(Application.class, args);
  }

  @GetMapping("/")
  public String home() {
    return "Hello from HR Management Platform";
  }
}