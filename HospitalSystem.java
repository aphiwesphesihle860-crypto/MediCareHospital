package com.mycompany.medicarehospital;

import java.util.ArrayList;

public class HospitalSystem {
    private ArrayList<Patient> patients;
    private String[] bedNumbers;
    private String[] bedOccupants;
    private final int TOTAL_BEDS = 20;

    public HospitalSystem() {
        patients = new ArrayList<>();
        bedNumbers = new String[TOTAL_BEDS];
        bedOccupants = new String[TOTAL_BEDS];
        for (int i = 0; i < TOTAL_BEDS; i++) {
            bedNumbers[i] = String.format("B%02d", i + 1);
            bedOccupants[i] = null;
        }
    }

    public boolean registerPatient(Patient p) {
        if (searchPatient(p.getPatientID())!= null) {
            return false;
        }
        patients.add(p);
        return true;
    }

    public Patient searchPatient(String id) {
        for (int i = 0; i < patients.size(); i++) {
            if (patients.get(i).getPatientID().equalsIgnoreCase(id)) {
                return patients.get(i);
            }
        }
        return null;
    }

    public boolean updatePatient(String id, String firstName, String lastName, int age, String condition) {
        Patient p = searchPatient(id);
        if (p == null) return false;
        if (firstName!= null &&!firstName.isEmpty()) p.setFirstName(firstName);
        if (lastName!= null &&!lastName.isEmpty()) p.setLastName(lastName);
        if (age > 0) p.setAge(age);
        if (condition!= null &&!condition.isEmpty()) p.setMedicalCondition(condition);
        return true;
    }

    public boolean deletePatient(String id) {
        Patient p = searchPatient(id);
        if (p!= null) {
            if (p instanceof Inpatient) {
                String bed = ((Inpatient) p).getBedNumber();
                if (bed!= null) releaseBed(bed);
            }
            patients.remove(p);
            return true;
        }
        return false;
    }

    public void displayAllPatients() {
        if (patients.isEmpty()) {
            System.out.println("No patients registered.");
        } else {
            for (int i = 0; i < patients.size(); i++) {
                System.out.println(patients.get(i).displayDetails());
            }
        }
    }

    public boolean allocateBed(String patientID, String bedNo) {
        Patient p = searchPatient(patientID);
        if (p == null || p.getCategory()!= PatientCategory.Inpatient) {
            System.out.println("Error: Only Inpatients can be allocated a bed.");
            return false;
        }
        for (int i = 0; i < TOTAL_BEDS; i++) {
            if (bedNumbers[i].equalsIgnoreCase(bedNo)) {
                if (bedOccupants[i]!= null) {
                    System.out.println("Error: Bed already occupied.");
                    return false;
                }
                bedOccupants[i] = patientID;
                ((Inpatient) p).setBedNumber(bedNumbers[i]);
                System.out.println("Bed " + bedNumbers[i] + " allocated to " + patientID);
                return true;
            }
        }
        System.out.println("Error: Bed number not found.");
        return false;
    }

    public boolean releaseBed(String bedNo) {
        for (int i = 0; i < TOTAL_BEDS; i++) {
            if (bedNumbers[i].equalsIgnoreCase(bedNo)) {
                if (bedOccupants[i] == null) return false;
                String pid = bedOccupants[i];
                bedOccupants[i] = null;
                Patient p = searchPatient(pid);
                if (p instanceof Inpatient) ((Inpatient) p).setBedNumber(null);
                return true;
            }
        }
        return false;
    }

    public void displayWardLayout() {
        System.out.println("\n--- Ward Layout (4 x 5) ---");
        for (int i = 0; i < TOTAL_BEDS; i++) {
            String status = (bedOccupants[i] == null)? "[Empty]" : "[Occupied: " + bedOccupants[i] + "]";
            System.out.print(bedNumbers[i] + status + "\t");
            if ((i + 1) % 5 == 0) System.out.println();
        }
    }

    public void displayAvailableBeds() {
        System.out.print("Available beds: ");
        int count = 0;
        for (int i = 0; i < TOTAL_BEDS; i++) {
            if (bedOccupants[i] == null) {
                System.out.print(bedNumbers[i] + " ");
                count++;
            }
        }
        System.out.println("\nTotal available: " + count);
    }

    public void displayOccupiedBeds() {
        System.out.println("Occupied beds:");
        for (int i = 0; i < TOTAL_BEDS; i++) {
            if (bedOccupants[i]!= null) {
                System.out.println(bedNumbers[i] + " -> " + bedOccupants[i]);
            }
        }
    }

    public void generateReports() {
        System.out.println("\n===== HOSPITAL REPORT =====");
        System.out.println("Total Patients: " + patients.size());
        int occupied = 0;
        for (int i = 0; i < TOTAL_BEDS; i++) if (bedOccupants[i]!= null) occupied++;
        System.out.println("Total Beds: " + TOTAL_BEDS);
        System.out.println("Occupied Beds: " + occupied);
        System.out.println("Available Beds: " + (TOTAL_BEDS - occupied));
        System.out.println("\n--- Patient List ---");
        displayAllPatients();
        displayWardLayout();
    }
}