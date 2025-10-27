package com.example.sesson04;

import java.util.Scanner;

public class Electronics extends Product{
    private String Brand;

    public Electronics(int id, String name, float price, String brand) {
        super(id, name, price);
        Brand = brand;
    }
    public Electronics(){
        super();
    }

    public String getBrand() {
        return Brand;
    }

    public void setBrand(String brand) {
        if (Brand==null||Brand.trim().isEmpty()){
            throw new IllegalArgumentException("danh sách khng đc bỏ trống");
        }
        Brand = brand;
    }
    public void input(){
        super.input();
        Scanner sc = new Scanner(System.in);
        while (true) {
            try {
                 System.out.println("nhâp brand:");
                 String Brand = sc.nextLine();
                 setBrand(Brand);
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    @Override
    public String toString() {
        return "Electronics{" +
                "Brand='" + Brand + '\'' +
                '}';
    }
}
