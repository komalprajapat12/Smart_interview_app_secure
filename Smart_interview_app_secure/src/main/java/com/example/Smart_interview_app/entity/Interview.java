package com.example.Smart_interview_app.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Interview {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;

private int candidateId;

private String candidateEmail;

private String candidateName;

private String date;

private String time;

private String interviewer;

private String meetingLink;

private String status="pending";

public int getId() {
    return id;
}

public void setId(int id) {
    this.id = id;
}

public int getCandidateId() {
    return candidateId;
}

public void setCandidateId(int candidateId) {
    this.candidateId = candidateId;
}

public String getCandidateName() {
    return candidateName;
}

public void setCandidateName(String candidateName) {
    this.candidateName = candidateName;
}

public String getCandidateEmail() {
    return candidateEmail;
}

public void setCandidateEmail(String candidateEmail) {
    this.candidateEmail = candidateEmail;
}

public String getDate() {
    return date;
}

public void setDate(String date) {
    this.date = date;
}

public String getTime() {
    return time;
}

public void setTime(String time) {
    this.time = time;
}

public String getInterviewer() {
    return interviewer;
}

public void setInterviewer(String interviewer) {
    this.interviewer = interviewer;
}

    public void setMeetingLink(String meetingLink) {

        if (meetingLink != null && !meetingLink.isEmpty()) {

            // 🔹 Remove spaces
            meetingLink = meetingLink.trim();

            // 🔹 If user pasted multiple links with '|', take first one
            if (meetingLink.contains("|")) {
                meetingLink = meetingLink.split("\\|")[0].trim();
            }

            // 🔹 Add https:// if missing
            if (!meetingLink.startsWith("http://") && !meetingLink.startsWith("https://")) {
                meetingLink = "https://" + meetingLink;
            }

            // 🔹 Validate it's Google Meet link
            if (!meetingLink.contains("meet.google.com")) {
                throw new IllegalArgumentException("Only Google Meet links are allowed!");
            }
        }

        this.meetingLink = meetingLink;
    }
   

    public String getMeetingLink() {
        return meetingLink;
    }

public String getStatus() {
    return status;
}

public void setStatus(String status) {
    this.status = status;
}

}