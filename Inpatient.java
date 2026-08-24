package com.mycompany.medicarehospital;

public class Inpatient extends Patient {
    private String wardNumber;
    private String bedNumber;

    public Inpatient(String patientID, String firstName, String lastName, int age, String gender, String medicalCondition, String wardNumber, String bedNumber) {
        super(patientID, firstName, lastName, age, gender, medicalCondition, PatientCategory.Inpatient);
        this.wardNumber = wardNumber;
        this.bedNumber = bedNumber;
    }

    public String getWardNumber() { return wardNumber; }
    public String getBedNumber() { return bedNumber; }
    public void setWardNumber(String wardNumber) { this.wardNumber = wardNumber; }
    public void setBedNumber(String bedNumber) { this.bedNumber = bedNumber; }

    @Override
    public String displayDetails() {
        String bedInfo = (bedNumber == null)? "Not Allocated" : bedNumber;
        return super.displayDetails() + ", Ward: " + wardNumber + ", Bed: " + bedInfo;
    }
}