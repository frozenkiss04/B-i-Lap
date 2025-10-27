package com.example.model;

public class Person {
    private String name;
    private String gender;
    private int age;

    public Person(String name, String gender, int age) {
        this.name = name;
        this.gender = gender;
        if (age > 0) {
            this.age = age;
        } else {
            this.age = 1;
        }
    }

    public void updateAge(int newAge) {
        if (newAge > 0) {
            this.age = newAge;
            System.out.println("Cập nhật tuổi thành công!");
        } else {
            System.out.println("Tuổi phải lớn hơn 0. Cập nhật thất bại.");
        }
    }


    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public int getAge() {
        return age;
    }
}
