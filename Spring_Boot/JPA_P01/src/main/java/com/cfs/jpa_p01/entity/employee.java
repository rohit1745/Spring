package com.cfs.jpa_p01.entity;

import jakarta.persistence.*;
import org.springframework.context.annotation.Primary;


//create database jpa_p01;
//use jpa_p01;
//create table employee(
//        id int primary key auto_increment,
//        name varchar(30) not null,
//        emial varchar(20) not null,
//        department varchar(20) not null,
//        salary double not null
//        );



@Entity
public class employee {


    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer ID;

    @Column(nullable = false,length = 30)
    private String name;

    @Column(nullable = false,length = 30)
    private String email;

    @Column(nullable = false,length = 20)
    private String department;

    @Column(nullable = false,length = 30)
    private Double salary;




    public employee()
    {

    }

    public employee(Integer ID, String name, String email, String department, Double salary) {
        this.ID = ID;
        this.name = name;
        this.email = email;
        this.department = department;
        this.salary = salary;

    }

    public Integer getID() {
        return ID;
    }

    public void setID(Integer ID) {
        this.ID = ID;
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

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }
}

