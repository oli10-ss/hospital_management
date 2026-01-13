package org.example;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.PriorityBlockingQueue;

public class Hospital {
    private final String name;
    private final PriorityBlockingQueue<Patient> waitingQueue;
    private final List<Patient> activePatients;
    private final List<Patient> dischargedPatients;
    private final Map<String, Boolean> doctors;
    private final List<String> hospitalLog;

    public Hospital(String name) {
        this.name = name;
        this.waitingQueue = new PriorityBlockingQueue<>();
        this.activePatients = new ArrayList<>();
        this.dischargedPatients = new ArrayList<>();
        this.hospitalLog = new ArrayList<>();
        this.doctors = new HashMap<>();

        initializeDoctors();
        logEvent("Spitali " + name + " u hap");
    }

    private void initializeDoctors() {
        doctors.put("Dr. Lore", true);
        doctors.put("Dr. Ledion", true);
        doctors.put("Dr. Selin", true);
    }

    public void admitPatient(Patient patient) {
        waitingQueue.add(patient);
        activePatients.add(patient);
        logEvent("Pacienti " + patient.getName() + " u pranua. Prioritet: " +
                patient.getPriority().getDescription());
    }

    public void processPatients() {
        logEvent("Fillimi i procesimit te pacientëve");

        List<Patient> processed = new ArrayList<>();

        for (Patient patient : waitingQueue) {
            if (patient.getStatus().equals("Ne pritje")) {
                boolean canTreat = startTreatment(patient);
                if (canTreat) {
                    processed.add(patient);
                }
            }
        }

        waitingQueue.removeAll(processed);
        updatePatientStatuses();
        logEvent("Përfundimi i procesimit");
    }

    private boolean startTreatment(Patient patient) {
        String doctor = getAvailableDoctor();

        if (doctor != null) {
            doctors.put(doctor, false);
            patient.setTreatmentStartTime(LocalDateTime.now());
            patient.setStatus("Ne trajtim");
            patient.addToHistory("Filloi trajtimi me " + doctor);

            logEvent("Pacienti " + patient.getName() + " filloi trajtimin me " + doctor);
            return true;
        }

        logEvent("Nuk ka mjek te lirë për " + patient.getName());
        return false;
    }

    private void updatePatientStatuses() {
        Iterator<Patient> iterator = activePatients.iterator();

        while (iterator.hasNext()) {
            Patient patient = iterator.next();

            if (patient.getStatus().equals("Ne trajtim")) {
                long treatmentTime = patient.getWaitingTime();

                if (treatmentTime > 30) {
                    patient.setStatus("I shkarkuar");
                    patient.addToHistory("Pacienti u shkarkua");

                    releaseDoctor(patient);
                    iterator.remove();
                    dischargedPatients.add(patient);

                    logEvent("Pacienti " + patient.getName() + " u shkarkua");
                }
            }
        }
    }

    private String getAvailableDoctor() {
        return doctors.entrySet().stream()
                .filter(Map.Entry::getValue)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
    }

    private void releaseDoctor(Patient patient) {
        for (Map.Entry<String, Boolean> entry : doctors.entrySet()) {
            if (!entry.getValue()) {
                doctors.put(entry.getKey(), true);
                break;
            }
        }
    }

    public void addEmergencyPatient(Patient patient) {
        patient.setPriority(PriorityLevel.RED);
        waitingQueue.add(patient);
        activePatients.add(patient);
        logEvent("Emergjence: " + patient.getName() + " u shtua");
    }

    private void logEvent(String event) {
        String logEntry = LocalDateTime.now() + " - " + event;
        hospitalLog.add(logEntry);
        System.out.println(logEntry);
    }

    public void printStatus() {
        System.out.println("\n=== Statusi i Spitalit " + name + " ===");
        System.out.println("Pacientë ne pritje: " + waitingQueue.size());
        System.out.println("Pacientë aktivë: " + activePatients.size());
        System.out.println("Pacientë të shkarkuar: " + dischargedPatients.size());

        System.out.println("\nRadha e pritjes:");
        if (waitingQueue.isEmpty()) {
            System.out.println("Nuk ka pacientë");
        } else {
            waitingQueue.forEach(System.out::println);
        }

        System.out.println("\nMjekët e lirë: " +
                doctors.values().stream().filter(b -> b).count() + "/" + doctors.size());
    }

    public PriorityBlockingQueue<Patient> getWaitingQueue() {
        return waitingQueue;
    }

    public List<Patient> getActivePatients() {
        return activePatients;
    }
}