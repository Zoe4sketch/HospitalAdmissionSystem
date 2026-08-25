/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hospitaladmissionsystemm;

/**
 *
 * @author thandeka
 */
import java.util.*;

public class WardManager {
    private final List<Patient> patients = new ArrayList<>();
    private final Map<String, String> bedAllocations = new HashMap<>(); // BedID -> PatientID
    private final String[] beds = new String[20];

    public WardManager() {
        for (int i = 1; i <= 20; i++) {
            beds[i - 1] = String.format("B%02d", i);
        }
    }

    public boolean registerPatient(Patient patient) {
        if (findPatientById(patient.getPatientId()) != null) return false;
        patients.add(patient);
        return true;
    }

    public Patient findPatientById(String id) {
        return patients.stream().filter(p -> p.getPatientId().equalsIgnoreCase(id)).findFirst().orElse(null);
    }

    public boolean updatePatient(String id, String fName, String lName, int age, String gender, String condition) {
        Patient p = findPatientById(id);
        if (p == null) return false;
        p.setFirstName(fName);
        p.setLastName(lName);
        p.setAge(age);
        p.setGender(gender);
        p.setMedicalCondition(condition);
        return true;
    }

    public boolean deletePatient(String id) {
        Patient p = findPatientById(id);
        if (p == null) return false;
        if (p instanceof Inpatient) {
            releaseBed(((Inpatient) p).getBedNumber());
        }
        patients.remove(p);
        return true;
    }

    public String allocateBed(String bedId, String patientId) {
        Patient p = findPatientById(patientId);
        if (p == null) return "Error: Patient not found.";
        if (p.getCategory() != PatientCategory.INPATIENT) return "Error: Only Inpatients can be allocated beds.";
        if (!isValidBed(bedId)) return "Error: Invalid bed selection.";
        if (bedAllocations.containsKey(bedId)) return "Error: Bed already occupied.";
        if (bedAllocations.containsValue(patientId)) return "Error: Patient already has a bed assignment.";

        bedAllocations.put(bedId, patientId);
        ((Inpatient) p).setBedNumber(bedId);
        return "SUCCESS";
    }

    public boolean releaseBed(String bedId) {
        if (!bedAllocations.containsKey(bedId)) return false;
        String patientId = bedAllocations.remove(bedId);
        Patient p = findPatientById(patientId);
        if (p instanceof Inpatient) {
            ((Inpatient) p).setBedNumber("None");
        }
        return true;
    }

    public String getWardLayoutString() {
        StringBuilder sb = new StringBuilder("--- Current Ward Layout (4x5) ---\n");
        for (int i = 0; i < beds.length; i++) {
            String bed = beds[i];
            String status = bedAllocations.containsKey(bed) ? "[X]" : "[  ]";
            sb.append(bed).append(status).append("\t");
            if ((i + 1) % 5 == 0) sb.append("\n");
        }
        return sb.toString();
    }

    public String getAvailableBedsString() {
        StringBuilder sb = new StringBuilder("Available Beds: ");
        for (String bed : beds) {
            if (!bedAllocations.containsKey(bed)) sb.append(bed).append(" ");
        }
        return sb.toString();
    }

    public String getOccupiedBedsString() {
        StringBuilder sb = new StringBuilder("Occupied Beds:\n");
        bedAllocations.forEach((bed, pId) -> sb.append(bed).append(" -> Patient ID: ").append(pId).append("\n"));
        return sb.toString();
    }

    public String getAllPatientsReport(boolean sortBySurname) {
        if (patients.isEmpty()) return "No patients registered.";
        List<Patient> sortedList = new ArrayList<>(patients);
        sortedList.sort(sortBySurname ? Comparator.comparing(Patient::getLastName) : Comparator.comparing(Patient::getPatientId));
        
        StringBuilder sb = new StringBuilder("--- Registered Patients List ---\n\n");
        sortedList.forEach(p -> sb.append(p.getDetailsString()).append("-----------------------\n"));
        return sb.toString();
    }

    public String getWardPerformanceMetrics() {
        int totalPatients = patients.size();
        int occupiedBeds = bedAllocations.size();
        double occupancyPercentage = ((double) occupiedBeds / beds.length) * 100;

        return String.format("====== WARD PERFORMANCE REPORT ======\n" +
                "Total Registered Patients: %d\n" +
                "Total Occupied Beds:       %d\n" +
                "Total Available Beds:      %d\n" +
                "Ward Occupancy Rate:       %.2f%%\n" +
                "=====================================",
                totalPatients, occupiedBeds, (beds.length - occupiedBeds), occupancyPercentage);
    }

    private boolean isValidBed(String bedId) {
        return Arrays.asList(beds).contains(bedId.toUpperCase());
    }

    public List<Patient> getPatients() { return patients; }
    public Map<String, String> getBedAllocations() { return bedAllocations; }
}
