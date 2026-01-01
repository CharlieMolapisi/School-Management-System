package com.example.awdassignment5.model.BEANS;

import java.time.LocalDate;
import java.util.Map;

public class Student {
    private int id;
    private String firstName;
    private String lastName;
    private String birthCertificateNo;
    private String gender;
    private LocalDate dob;
    private String address;
    private String guardianName;
    private String guardianContactNo;
    private String guardianEmail;
    private LocalDate registrationDate;
    private String status;    // Active, Inactive, Graduated, Transferred
    private Integer classId;
    private String notes;
    private Integer userId;

    // View/helper fields
    private String className;
    private Map<String, Double> subjectAverages;
    private Double overallAverage;

    public Student() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getBirthCertificateNo() { return birthCertificateNo; }
    public void setBirthCertificateNo(String birthCertificateNo) { this.birthCertificateNo = birthCertificateNo; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public LocalDate getDob() { return dob; }
    public void setDob(LocalDate dob) { this.dob = dob; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getGuardianName() { return guardianName; }
    public void setGuardianName(String guardianName) { this.guardianName = guardianName; }

    public String getGuardianContactNo() { return guardianContactNo; }
    public void setGuardianContactNo(String guardianContactNo) { this.guardianContactNo = guardianContactNo; }

    public String getGuardianEmail() { return guardianEmail; }
    public void setGuardianEmail(String guardianEmail) { this.guardianEmail = guardianEmail; }

    public LocalDate getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDate registrationDate) { this.registrationDate = registrationDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Integer getClassId() { return classId; }
    public void setClassId(Integer classId) { this.classId = classId; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }

    public Map<String, Double> getSubjectAverages() { return subjectAverages; }
    public void setSubjectAverages(Map<String, Double> subjectAverages) { this.subjectAverages = subjectAverages; }

    public Double getOverallAverage() { return overallAverage; }
    public void setOverallAverage(Double overallAverage) { this.overallAverage = overallAverage; }
}


