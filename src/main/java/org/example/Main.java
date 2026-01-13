package org.example;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Hospital hospital = new Hospital("Spitali Qendror");

        System.out.println("Sistemi i Menaxhimit te Spitalit");

        hospital.admitPatient(new Patient("Lorela Keta", 35, "Dhimbje krahu", 8));
        hospital.admitPatient(new Patient("Lorna Hysa", 45, "Thyerje këmbe", 7));
        hospital.admitPatient(new Patient("Armir Shahini", 28, "Etje", 4));

        boolean running = true;

        while (running) {
            System.out.println("Menu:");
            System.out.println("1. Shto pacient te ri");
            System.out.println("2. Shto emergjence");
            System.out.println("3. Proceso pacientët");
            System.out.println("4. Shfaq statusin");
            System.out.println("5. Dil");
            System.out.print("Zgjedhja: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Emri: ");
                    String name = scanner.nextLine();
                    System.out.print("Mosha: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Simptomat: ");
                    String symptoms = scanner.nextLine();
                    System.out.print("Niveli i dhimbjes (1-10): ");
                    int pain = scanner.nextInt();

                    Patient patient = new Patient(name, age, symptoms, pain);
                    hospital.admitPatient(patient);
                    System.out.println("Pacienti u shtua");
                    break;

                case 2:
                    System.out.print("Emri: ");
                    String emName = scanner.nextLine();
                    System.out.print("Mosha: ");
                    int emAge = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Simptomat: ");
                    String emSymptoms = scanner.nextLine();
                    System.out.print("Niveli i dhimbjes (1-10): ");
                    int emPain = scanner.nextInt();

                    Patient emergency = new Patient(emName, emAge, emSymptoms, emPain);
                    hospital.addEmergencyPatient(emergency);
                    System.out.println("Emergjenca u shtua");
                    break;

                case 3:
                    hospital.processPatients();
                    break;

                case 4:
                    hospital.printStatus();
                    break;

                case 5:
                    running = false;
                    System.out.println("Dalje nga sistemi");
                    break;

                default:
                    System.out.println("Zgjedhje e gabuar");
            }
        }

        scanner.close();
    }
}
