package com.example.tagra;

import org.springframework.stereotype.Component;

@Component
public class Student {
    private Integer age;

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getRollnp() {
        return rollnp;
    }

    public void setRollnp(Integer rollnp) {
        this.rollnp = rollnp;
    }

    public Integer getAddress() {
        return address;
    }

    public void setAddress(Integer address) {
        this.address = address;
    }

    private String name;
    private Integer rollnp;
    private Integer address;
}
