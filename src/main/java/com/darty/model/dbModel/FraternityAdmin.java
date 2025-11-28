package com.darty.model.dbModel;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "fraternity_admins")
public class FraternityAdmin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "university", nullable = false, unique = false)
    private String university;

    @Column(name = "fraternity_name", nullable = false, unique = true)
    private String fraternityName;

    @Column(name = "password", nullable = false, unique = false)
    private String password;

    @Column(name = "university_email", nullable = false, unique = true)
    private String universityEmail;

    public FraternityAdmin() {
    }

    public FraternityAdmin(String university, String fraternityName, String password, String universityEmail) {
        this.university = university;
        this.fraternityName = fraternityName;
        this.password = password;
        this.universityEmail = universityEmail;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUniversity() {
        return university;
    }

    public void setUniversity(String university) {
        this.university = university;
    }

    public String getFraternityName() {
        return fraternityName;
    }

    public void setFraternityName(String fraternityName) {
        this.fraternityName = fraternityName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUniversityEmail() {
        return universityEmail;
    }

    public void setUniversityEmail(String universityEmail) {
        this.universityEmail = universityEmail;
    }

    @Override
    public String toString() {
        return "FraternityAdmins{" +
                "id=" + id +
                ", university='" + university + '\'' +
                ", fraternityName='" + fraternityName + '\'' +
                ", password='" + password + '\'' +
                ", universityEmail='" + universityEmail + '\'' +
                '}';
    }

}
