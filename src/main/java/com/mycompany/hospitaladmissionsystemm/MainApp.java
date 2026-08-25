/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospitaladmissionsystemm;

/**
 *
 * @author thandeka
 */
import javax.swing.JOptionPane;

public class MainApp {
    private static final WardManager manager = new WardManager();

    public static void main(String[] args) {
        while (true) {
            String menu = """
                    === MEDICARE HOSPITAL ADMISSION SYSTEM ===
                    1. Register New Patient
                    2. Search Patient by ID
                    3. Update Patient Details
                    4. Delete Patient
                    5. Allocate Bed to Inpatient
                    6. Release Bed
                    7. View Complete Ward Layout
                    8. Generate Ward Reports
                    9. Exit Application
                    
                    Enter your choice (1-9):""";

            String input = JOptionPane.showInputDialog(null, menu);
            if (input == null || input.trim().isEmpty()) continue;

            int choice;
            try {
                choice = Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Please enter a valid choice number.");
                continue;
            }

            switch (choice) {
                case 1 -> handleRegister();
                case 2 -> handleSearch();
                case 3 -> handleUpdate();
                case 4 -> handleDelete();
                case 5 -> handleBedAllocation();
                case 6 -> handleReleaseBed();
                case 7 -> JOptionPane.showMessageDialog(null, manager.getWardLayoutString());
                case 8 -> handleReports();
                case 9 -> {
                    JOptionPane.showMessageDialog(null, "Exiting System. Goodbye!");
                    return;
                }
                default -> JOptionPane.showMessageDialog(null, "Invalid choice. Please select 1-9.");
            }
        }
    }

    private static void handleRegister() {
        String id = JOptionPane.showInputDialog(null, "Enter Patient ID:");
        String fName = JOptionPane.showInputDialog(null, "Enter First Name:");
        String lName = JOptionPane.showInputDialog(null, "Enter Last Name:");
        int age = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter Age:"));
        String gender = JOptionPane.showInputDialog(null, "Enter Gender:");
        String condition = JOptionPane.showInputDialog(null, "Enter Medical Condition:");
        
        String catMenu = "Select Category:\n1. INPATIENT\n2. OUTPATIENT\n3. EMERGENCY";
        int catChoice = Integer.parseInt(JOptionPane.showInputDialog(null, catMenu));

        Patient patient;
switch (catChoice) {
    case 1:
        patient = new Inpatient(id, fName, lName, age, gender, condition, "W01", "None");
        break;
    case 2:
        patient = new Patient(id, fName, lName, age, gender, condition, PatientCategory.OUTPATIENT);
        break;
    default:
        patient = new Patient(id, fName, lName, age, gender, condition, PatientCategory.EMERGENCY);
        break;
}

        if (manager.registerPatient(patient)) {
            JOptionPane.showMessageDialog(null, "Patient successfully registered!");
        } else {
            JOptionPane.showMessageDialog(null, "Registration failed. Duplicate Patient ID.");
        }
    }

    private static void handleSearch() {
        String id = JOptionPane.showInputDialog(null, "Enter Patient ID to search:");
        Patient p = manager.findPatientById(id);
        if (p != null) {
            JOptionPane.showMessageDialog(null, p.getDetailsString());
        } else {
            JOptionPane.showMessageDialog(null, "Patient not found.");
        }
    }

    private static void handleUpdate() {
        String id = JOptionPane.showInputDialog(null, "Enter Patient ID to update:");
        if (manager.findPatientById(id) == null) {
            JOptionPane.showMessageDialog(null, "Patient not found.");
            return;
        }
        String fName = JOptionPane.showInputDialog(null, "Enter New First Name:");
        String lName = JOptionPane.showInputDialog(null, "Enter New Last Name:");
        int age = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter New Age:"));
        String gender = JOptionPane.showInputDialog(null, "Enter New Gender:");
        String condition = JOptionPane.showInputDialog(null, "Enter New Medical Condition:");

        manager.updatePatient(id, fName, lName, age, gender, condition);
        JOptionPane.showMessageDialog(null, "Details updated successfully.");
    }

    private static void handleDelete() {
        String id = JOptionPane.showInputDialog(null, "Enter Patient ID to remove:");
        if (manager.deletePatient(id)) {
            JOptionPane.showMessageDialog(null, "Patient record removed.");
        } else {
            JOptionPane.showMessageDialog(null, "Failed. Patient ID not found.");
        }
    }

    private static void handleBedAllocation() {
        String available = manager.getAvailableBedsString();
        String pId = JOptionPane.showInputDialog(null, "Enter Inpatient ID:");
        String bId = JOptionPane.showInputDialog(null, available + "\nEnter Target Bed ID (e.g., B01):");

        String result = manager.allocateBed(bId, pId);
        if (result.equals("SUCCESS")) {
            JOptionPane.showMessageDialog(null, "Bed assigned successfully!");
        } else {
            JOptionPane.showMessageDialog(null, result);
        }
    }

    private static void handleReleaseBed() {
        String occupied = manager.getOccupiedBedsString();
        String bId = JOptionPane.showInputDialog(null, occupied + "\nEnter Bed ID to vacate:");
        if (manager.releaseBed(bId)) {
            JOptionPane.showMessageDialog(null, "Bed released successfully.");
        } else {
            JOptionPane.showMessageDialog(null, "Failed. Bed is already empty.");
        }
    }

    private static void handleReports() {
        String sortMenu = "Sort Patients List By:\n1. Patient ID\n2. Last Name";
        int sortingMode = Integer.parseInt(JOptionPane.showInputDialog(null, sortMenu));
        
        String listReport = manager.getAllPatientsReport(sortingMode == 2);
        String metricsReport = manager.getWardPerformanceMetrics();
        
        JOptionPane.showMessageDialog(null, listReport);
        JOptionPane.showMessageDialog(null, metricsReport);
    }
}
