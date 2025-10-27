package com.example.sesson04;

import java.util.Scanner;

public class Product {
    protected int id;
    protected String name;
    protected float price;

    public Product(int id, String name, float price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public Product() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <0){
            throw new IllegalArgumentException("ID phải lớn hơn 0");
        }
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name == null|| name.trim().isEmpty()){
            throw new IllegalArgumentException("Tên không đc bỏ trống!");
        }
        this.name = name.trim();
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        if(price<0){
            throw new IllegalArgumentException("Giá phải > 0");
        }
        this.price = price;
    }
    public void input(){
        Scanner sc = new Scanner(System.in);
        while (true) {
            try {
                 System.out.println("nhập ID:");
                 int id = Integer.parseInt(sc.nextLine());
                 setId(id);
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
        while (true) {
            try {
                System.out.println("Nhập tên:");
                String name = sc.nextLine();
                setName(name);
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
        while (true) {
            try {
                 System.out.println("nhập giá:");
                 float price = Float.parseFloat(sc.nextLine());
                 setPrice(price);
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}
