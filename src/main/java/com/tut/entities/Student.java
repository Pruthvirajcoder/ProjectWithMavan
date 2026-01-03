package com.tut.entities;

import javax.persistence.*;

@Entity
@Table( name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long studentId;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Column( name = "student_name", length = 100, unique = true)
    private String name;

    @Column(name="student_college", length = 200, nullable = true)
    private String college;

    private String phone;


    private String fatherName;

    private boolean active=true;



    @Lob
    private String about;

    public boolean isActive() {
        return active;
    }

    public long getStudentId() {
        return studentId;
    }

    public void setStudentId(long studentId) {
        this.studentId = studentId;
    }
    public void setActive(boolean active) {
        this.active = active;
    }

    public String getCollege() {
        return college;
    }

    public void setCollege(String college) {
        this.college = college;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getFatherName() {
        return fatherName;
    }

    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }

    public String getAbout() {
        return about;
    }

    public void setAbout(String about) {
        this.about = about;
    }

}
