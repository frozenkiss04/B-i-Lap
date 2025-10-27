package com.example.sesson02;

import java.util.Scanner;

public class TrainingManagement {
    private Scanner scanner;

    public TrainingManagement(Scanner scanner) {
        this.scanner = scanner;
    }

    // Nhập ID
    public String getId() {
        System.out.print("Nhập ID: ");
        return scanner.nextLine().trim();
    }

    // Nhập thông tin Trainee (trừ ID)
    public Trainee getTrainee() {
        Trainee t = new Trainee();

        // Name
        while (true) {
            try {
                System.out.print("Nhập tên: ");
                t.setName(scanner.nextLine());
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        // Gender
        while (true) {
            try {
                System.out.print("Nhập giới tính (male/female): ");
                t.setGender(scanner.nextLine());
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        // Age
        while (true) {
            try {
                System.out.print("Nhập tuổi: ");
                t.setAge(Byte.parseByte(scanner.nextLine()));
                break;
            } catch (NumberFormatException e) {
                System.out.println("❌ Tuổi phải là số.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        return t;
    }
}

