package com.dpiataikin.notificationssystem.mailworker.springconsullastlastlast;

import org.springframework.beans.PropertyAccessException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RefreshScope
@RequestMapping("/api/v1")
public class Controller {

    @Autowired
    private Config config;

    //@Value("${app.client.enabled}")
    //private Boolean enabled;

    @GetMapping("/hello")
    public String hello() {
        return "Hello";
    }


    @GetMapping("/config")
    public ConfigDto config() {
        return new ConfigDto(config.getEnabled(), config.getName());
        //return new ConfigDto(enabled, "configDto");
    }
}
