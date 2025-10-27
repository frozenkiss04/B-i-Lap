package com.example.sesson04;

import java.util.Scanner;

public class Closing extends Product{
    private String size;

    public Closing(int id, String name, float price, String size) {
        super(id, name, price);
        this.size = size;
    }
    public Closing(){
        super();
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        if(size==null||size.trim().isEmpty()){
            throw new IllegalArgumentException("size không đc bỏ trống!");
        }
        this.size = size;
    }
    public void input(){
        super.input();
        Scanner sc = new Scanner(System.in);
        while (true) {
            try {
                 System.out.println("nhập size:");
                 String size = sc.nextLine();
                 setSize(size);
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    @Override
    public String toString() {
        return "Closing{" +
                "size='" + size + '\'' +
                '}';
    }
}
