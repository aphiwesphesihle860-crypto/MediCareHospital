package com.mycompany.medicarehospital;

import java.util.Scanner;

public class MediCareHospital {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HospitalSystem hospital = new HospitalSystem();
        int choice;

        do {
            System.out.println("\n===== MediCare Hospital System =====");
            System.out.println("1. Register Patient");
            System.out.println("2. Search Patient");
            System.out.println("3. Update Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Display All Patients");
            System.out.println("6. Allocate Bed");
            System.out.println("7. Release Bed");
            System.out.println("8. Display Ward Layout");
            System.out.println("9. Display Available Beds");
            System.out.println("10. Display Occupied Beds");
            System.out.println("11. Generate Reports");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Patient ID: "); String id = scanner.nextLine();
                    System.out.print("Enter First Name: "); String fn = scanner.nextLine();
                    System.out.print("Enter Last Name: "); String ln = scanner.nextLine();
                    System.out.print("Enter Age: "); int age = scanner.nextInt(); scanner.nextLine();
                    System.out.print("Enter Gender: "); String gender = scanner.nextLine();
                    System.out.print("Enter Medical Condition: "); String cond = scanner.nextLine();
                    System.out.print("Enter Category (1=Inpatient, 2=Outpatient, 3=Emergency): "); int cat = scanner.nextInt(); scanner.nextLine();
                    Patient newPatient;
                    if (cat == 1) {
                        System.out.print("Enter Ward Number: "); String ward = scanner.nextLine();
                        newPatient = new Inpatient(id, fn, ln, age, gender, cond, ward, null);
                    } else if (cat == 2) {
                        newPatient = new Patient(id, fn, ln, age, gender, cond, PatientCategory.Outpatient);
                    } else {
                        newPatient = new Patient(id, fn, ln, age, gender, cond, PatientCategory.Emergency);
                    }
                    if (hospital.registerPatient(newPatient)) System.out.println("Patient registered successfully.");
                    else System.out.println("Error: Patient ID already exists.");
                    break;
                case 2:
                    System.out.print("Enter Patient ID to search: "); String sid = scanner.nextLine();
                    Patient found = hospital.searchPatient(sid);
                    if (found!= null) System.out.println(found.displayDetails());
                    else System.out.println("Patient not found.");
                    break;
                case 3:
                    System.out.print("Enter Patient ID to update: "); String uid = scanner.nextLine();
                    System.out.print("Enter new First Name (leave blank to skip): "); String nfn = scanner.nextLine();
                    System.out.print("Enter new Last Name (leave blank to skip): "); String nln = scanner.nextLine();
                    System.out.print("Enter new Age (0 to skip): "); int nAge = scanner.nextInt(); scanner.nextLine();
                    System.out.print("Enter new Condition (leave blank to skip): "); String nCond = scanner.nextLine();
                    if (hospital.updatePatient(uid, nfn, nln, nAge, nCond)) System.out.println("Patient updated.");
                    else System.out.println("Patient not found.");
                    break;
                case 4:
                    System.out.print("Enter Patient ID to delete: "); String did = scanner.nextLine();
                    if (hospital.deletePatient(did)) System.out.println("Patient deleted.");
                    else System.out.println("Patient not found.");
                    break;
                case 5: hospital.displayAllPatients(); break;
                case 6:
                    System.out.print("Enter Patient ID: "); String pid = scanner.nextLine();
                    System.out.print("Enter Bed Number (B01-B20): "); String bed = scanner.nextLine();
                    hospital.allocateBed(pid, bed); break;
                case 7:
                    System.out.print("Enter Bed Number to release: "); String rb = scanner.nextLine();
                    if (hospital.releaseBed(rb)) System.out.println("Bed released.");
                    else System.out.println("Bed not found or already empty.");
                    break;
                case 8: hospital.displayWardLayout(); break;
                case 9: hospital.displayAvailableBeds(); break;
                case 10: hospital.displayOccupiedBeds(); break;
                case 11: hospital.generateReports(); break;
                case 0: System.out.println("Exiting system..."); break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice!= 0);
        scanner.close();
    }
}