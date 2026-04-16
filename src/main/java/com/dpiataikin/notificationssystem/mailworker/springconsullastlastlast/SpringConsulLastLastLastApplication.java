package com.dpiataikin.notificationssystem.mailworker.springconsullastlastlast;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringConsulLastLastLastApplication {

    public static void main(String[] args) {
        var app = SpringApplication.run(SpringConsulLastLastLastApplication.class, args);
        var env = app.getEnvironment();
        System.out.printf(env.getProperty("sdsd"));
    }

}
