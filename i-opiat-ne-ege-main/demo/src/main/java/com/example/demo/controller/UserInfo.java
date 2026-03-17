package com.example.demo.controller;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UserInfo {

    @JsonProperty("firstname")
    private String firstName;

    @JsonProperty("lastname")
    private String lastName;

    @JsonProperty("id")
    private Long id;

    @JsonProperty("age")
    private int age;

    public UserInfo(String firstName, String lastName, Long id, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.id = id;
        this.age = age;
    }

    public UserInfo() {
    }
    public int setAge(int age) { this.age = age;
        return age;
    }

    public int getAge() throws Exception {
        if(age > 0 && age < 100){
            return age;
        }
        else{
            throw new Exception("age is incorrect");
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
}
