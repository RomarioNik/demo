package com.example.demo.repository;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
//@Table(name = "users") // match name with tables name
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // do not generate id here
    private UUID id;
//    @Column(name = "name") // match names of columns
    private String name;
    private String email;
    private LocalDate birth;
    private Integer age;

    public User(UUID id, String name, String email, LocalDate birth, Integer age) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.birth = birth;
        this.age = age;
    }

    public User() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getBirth() {
        return birth;
    }

    public void setBirth(LocalDate birth) {
        this.birth = birth;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", birth=" + birth +
                ", age=" + age +
                '}';
    }
}
