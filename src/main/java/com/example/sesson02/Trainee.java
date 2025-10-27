package com.example.sesson02;

public class Trainee {
    private String id;
    private String name;
    private String gender;
    private byte age;

    public Trainee(){

    }

    public Trainee(String id, String name, String gender, byte age) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.age = age;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if(id==null || id.trim().isEmpty()){
            throw new IllegalArgumentException("Id is not empty!");
        }
        this.id=id.trim();

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name == null|| name.trim().isEmpty()){
            throw new IllegalArgumentException("Tên không được bỏ trống!");
        }
        this.name = name.trim();
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        if (gender == null) {
            throw new IllegalArgumentException(" Giới tính không được để trống.");
        }
        String lower = gender.toLowerCase();
        if (!lower.equals("male") && !lower.equals("female")) {
            throw new IllegalArgumentException(" Giới tính phải là 'male' hoặc 'female'.");
        }
        this.gender = lower;
    }

    public byte getAge() {
        return age;
    }

    public void setAge(byte age) {
        if (age < 6) {
            throw new IllegalArgumentException(" Tuổi phải >= 6.");
        }
        this.age = age;
    }
    @Override
    public String toString(){
        return String.format("%s| %s |%s |%d",id,name,gender,age);
    }
}
