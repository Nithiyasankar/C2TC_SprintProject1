package com.tnsif.studentservice.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Student {

    @Id
    @Column(name = "S_id")
    private int s_id;

    @Column(name = "S_name")
    private String s_name;

    @Column(name = "Year")
    private String year;

    @Column(name = "Department")
    private String department;

    @Column(name = "Email")
    private String email;

    @Column(name = "Phone")
    private String phone;   

    public Student() {
        super();
    }

    public Student(int s_id, String s_name, String year, String department, String email, String phone) {
        super();
        this.s_id = s_id;
        this.s_name = s_name;
        this.year = year;
        this.department = department;
        this.email = email;
        this.phone = phone;
    }

    public int getS_id() {
        return s_id;
    }

    public void setS_id(int s_id) {
        this.s_id = s_id;
    }

    public String getS_name() {
        return s_name;
    }

    public void setS_name(String s_name) {
        this.s_name = s_name;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return "Student [s_id=" + s_id + ", s_name=" + s_name + ", year=" + year +
               ", department=" + department + ", email=" + email + ", phone=" + phone + "]";
    }
}
