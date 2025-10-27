package com.example.model;

public class PersonManagement {

    private static void displayPersonInfo(Person person) {
        System.out.println("===== Thông tin Person =====");
        System.out.println("Tên: " + person.getName());
        System.out.println("Giới tính: " + person.getGender());
        System.out.println("Tuổi: " + person.getAge());
        System.out.println("============================");
    }

    public static void main(String[] args) {
        Person p = new Person("An", "Nam", 20);

        displayPersonInfo(p);
        p.updateAge(25);
        displayPersonInfo(p);

    }
}
