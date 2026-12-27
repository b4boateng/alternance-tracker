package com.portfolio.alternance_tracker.interview;

import com.portfolio.alternance_tracker.application.Application;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name ="interview_stages")
public class InterviewStage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = false, nullable = false)
    private String stageName;

    @Column(unique = false, nullable = false)
    private LocalDateTime scheduledAt;

    @Column(unique = false, nullable = true, columnDefinition = "TEXT")
    private String feedback;

    //boolean should be nullable until completed
    @Column(nullable = true, unique = false)
    private Boolean passed;

    @Column
    private String interviewerName;


    public InterviewStage(Boolean passed, String feedback, LocalDateTime scheduledAt, String stageName) {
        this.passed = passed;
        this.feedback = feedback;
        this.scheduledAt = scheduledAt;
        this.stageName = stageName;
    }

    public InterviewStage(Boolean passed, String feedback, LocalDateTime scheduledAt,  String stageName,  String interviewerName) {
        this.passed = passed;
        this.feedback = feedback;
        this.scheduledAt = scheduledAt;
        this.stageName = stageName;
        this.interviewerName = interviewerName;

    }

    public InterviewStage() {

    }

    public Boolean getPassed() {
        return passed;
    }

    public void setPassed(Boolean passed) {
        this.passed = passed;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public LocalDateTime getScheduledAt() {
        return scheduledAt;
    }

    public void setScheduledAt(LocalDateTime scheduledAt) {
        this.scheduledAt = scheduledAt;
    }

    public String getStageName() {
        return stageName;
    }

    public void setStageName(String stageName) {
        this.stageName = stageName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Application getApplication() {
        return application;
    }

    public void setApplication(Application application) {
        this.application = application;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "application_id")
    private Application application;


    public String getInterviewerName() {

        return interviewerName;
    }

    public void setInterviewerName(String interviewerName) {
        this.interviewerName = interviewerName;
    }

}
