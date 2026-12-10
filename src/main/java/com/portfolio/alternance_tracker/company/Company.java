package com.portfolio.alternance_tracker.company;

import com.portfolio.alternance_tracker.application.Application;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true, nullable = false)
    private String name;
    @Column(nullable = false)
    private String city;
    @Column(nullable = false, unique = false)
    private String industry;
    @Column(nullable = false, unique = false)
    private String websiteUrl;

    public Company() {

    }
    public Company(String name, String city, String industry, String websiteUrl) {
        this.name = name;
        this.city = city;
        this.industry = industry;
        this.websiteUrl = websiteUrl;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIndustry() {
        return industry;
    }

    public void setIndustry(String industry) {
        this.industry = industry;
    }

    public String getWebsiteUrl() {
        return websiteUrl;
    }

    public void setWebsiteUrl(String websiteUrl) {
        this.websiteUrl = websiteUrl;
    }

    @OneToMany(mappedBy = "company")
    private List<Application> applications;


}
