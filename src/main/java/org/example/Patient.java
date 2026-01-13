package org.example;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class Patient implements Comparable<Patient> {
    private static int nextId = 1;

    private final int id;
    private final String name;
    private final int age;
    private final String symptoms;
    private final LocalDateTime arrivalTime;
    private PriorityLevel priority;
    private String status;
    private LocalDateTime treatmentStartTime;
    private List<String> medicalHistory;

    public Patient(String name, int age, String symptoms, int painLevel) {
        this.id = nextId++;
        this.name = name;
        this.age = age;
        this.symptoms = symptoms;
        this.arrivalTime = LocalDateTime.now();
        this.priority = PriorityLevel.fromSymptoms(symptoms, painLevel);
        this.status = "Ne pritje";
        this.medicalHistory = new ArrayList<>();

        addToHistory("Pacienti u regjistrua. Simptomat: " + symptoms);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public PriorityLevel getPriority() {
        return priority;
    }

    public void setPriority(PriorityLevel priority) {
        this.priority = priority;
        addToHistory("Prioriteti u ndryshua ne: " + priority.getDescription());
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
        addToHistory("Statusi u ndryshua ne: " + status);
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public void setTreatmentStartTime(LocalDateTime time) {
        this.treatmentStartTime = time;
    }

    public long getWaitingTime() {
        if (treatmentStartTime != null) {
            return ChronoUnit.MINUTES.between(arrivalTime, treatmentStartTime);
        }
        return ChronoUnit.MINUTES.between(arrivalTime, LocalDateTime.now());
    }

    public void addToHistory(String entry) {
        medicalHistory.add(LocalDateTime.now() + " - " + entry);
    }

    public List<String> getMedicalHistory() {
        return new ArrayList<>(medicalHistory);
    }

    public int compareTo(Patient other) {
        int priorityCompare = Integer.compare(this.priority.getCode(), other.priority.getCode());
        if (priorityCompare == 0) {
            return this.arrivalTime.compareTo(other.arrivalTime);
        }
        return priorityCompare;
    }


    public String toString() {
        return String.format("Pacienti #%d: %s, %d vjec, %s | Prioritet: %s | Pritje: %d min",
                id, name, age, symptoms, priority.getDescription(), getWaitingTime());
    }
}