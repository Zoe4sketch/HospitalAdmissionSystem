package com.mycompany.hospitaladmissionsystemm;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

/**
 *
 * @author thandeka
 */
public class WardManagerTest {
    
    public WardManagerTest() {
    }

    @org.junit.jupiter.api.BeforeAll
    public static void setUpClass() throws Exception {
    }

    @org.junit.jupiter.api.AfterAll
    public static void tearDownClass() throws Exception {
    }

    private WardManager manager;

    @org.junit.jupiter.api.BeforeEach
    public void setUp() {
        manager = new WardManager();
    }

    @org.junit.jupiter.api.Test
    public void testRegisterPatient() {
        Patient p = new Patient("P001", "John", "Doe", 30, "M", "Stable", PatientCategory.OUTPATIENT);
        org.junit.jupiter.api.Assertions.assertTrue(manager.registerPatient(p));
        org.junit.jupiter.api.Assertions.assertEquals(1, manager.getPatients().size());
    }

    @org.junit.jupiter.api.Test
    public void testPreventDuplicatePatientIDs() {
        Patient p1 = new Patient("P001", "John", "Doe", 30, "M", "Stable", PatientCategory.OUTPATIENT);
        Patient p2 = new Patient("P001", "Jane", "Smith", 25, "F", "Critical", PatientCategory.EMERGENCY);
        org.junit.jupiter.api.Assertions.assertTrue(manager.registerPatient(p1));
        org.junit.jupiter.api.Assertions.assertFalse(manager.registerPatient(p2));
    }

    @org.junit.jupiter.api.Test
    public void testAllocateBedToInpatient() {
        Inpatient ip = new Inpatient("P005", "Sam", "Fisher", 45, "M", "Observation", "W01", "None");
        manager.registerPatient(ip);
        org.junit.jupiter.api.Assertions.assertTrue(manager.allocateBed("B01", "P005").equals("SUCCESS"));
        org.junit.jupiter.api.Assertions.assertEquals("P005", manager.getBedAllocations().get("B01"));
    }
}
