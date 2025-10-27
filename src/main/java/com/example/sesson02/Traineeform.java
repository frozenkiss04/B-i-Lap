package com.example.sesson02;

import java.util.Scanner;

public class Traineeform {
    private Scanner sc;

    public Traineeform(Scanner sc) {
        this.sc = sc;
    }
    public String getId() {
        System.out.print("Nhập ID: ");
        return sc.nextLine().trim();
    }


    public Trainee getTrainee() {
        Trainee t = new Trainee();

        while (true) {
            try {
                System.out.print("Nhập tên: ");
                t.setName(sc.nextLine());
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        // Gender
        while (true) {
            try {
                System.out.print("Nhập giới tính (male/female): ");
                t.setGender(sc.nextLine());
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        // Age
        while (true) {
            try {
                System.out.print("Nhập tuổi: ");
                t.setAge(Byte.parseByte(sc.nextLine()));
                break;
            } catch (NumberFormatException e) {
                System.out.println(" Tuổi phải là số.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        return t;
    }
}
