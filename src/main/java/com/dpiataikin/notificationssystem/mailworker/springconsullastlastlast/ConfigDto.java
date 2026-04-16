package com.dpiataikin.notificationssystem.mailworker.springconsullastlastlast;

public class ConfigDto {
    private Boolean enabled;
    private String name;

    public ConfigDto(Boolean enabled, String name) {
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



