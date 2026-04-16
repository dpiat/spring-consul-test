package com.dpiataikin.notificationssystem.mailworker.springconsullastlastlast;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
//@ConfigurationProperties(prefix = "app.client")
public class Config {
    private Boolean enabled;
    private String name;

    public Config() {
    }

    public Config(Boolean enabled, String name) {
        this.enabled = enabled;
        this.name = name;
    }

    public Boolean getEnabled() {
        return enabled;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
