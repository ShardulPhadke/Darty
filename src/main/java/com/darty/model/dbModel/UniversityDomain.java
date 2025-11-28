package com.darty.model.dbModel;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "university_domains")
public class UniversityDomain {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "university", nullable = false, unique = true)
    private String university;

    @Column(name = "email_domain", nullable = false, unique = true)
    private String emailDomain;

    public UniversityDomain() {}

    public UniversityDomain(String university, String emailDomain) {
        this.university = university;
        this.emailDomain = emailDomain;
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

    public String getEmailDomain() {
        return emailDomain;
    }

    public void setEmailDomain(String emailDomain) {
        this.emailDomain = emailDomain;
    }

    @Override
    public String toString() {
        return "UniversityDomain{" +
                "id=" + id +
                ", university='" + university + '\'' +
                ", emailDomain='" + emailDomain + '\'' +
                '}';
    }

}
