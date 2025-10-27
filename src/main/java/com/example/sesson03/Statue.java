package com.example.sesson03;

import java.util.Scanner;

public class Statue extends Item{
    private int weight;
    private String color;

    public Statue(String id, int value, String creator, int weight, String color) {
        super(id, value, creator);
        this.weight = weight;
        this.color = color;
    }

    public Statue() {
        super();
    }


    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        if(weight<=0 && weight>=2000){
            throw new IllegalArgumentException("Không đc nhập ngoài khoảng!");
        }
        this.weight = weight;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        if(color == null || color.trim().isEmpty()){
            throw new IllegalArgumentException("Không đc bỏ trống màu");
        }
        this.color = color.trim();
    }

    public void input(){
        super.intput();
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                 System.out.println("nhập cân nặng:");
                 int weight = Integer.parseInt(sc.nextLine());
                 setWeight(weight);
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
        while (true) {
            try {
                 System.out.println("Nhập màu sắc:");
                 String color = sc.nextLine();
                 setColor(color);
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    @Override
    public String toString() {
        return "Statue{" +
                "weight=" + weight +
                ", color='" + color + '\'' +
                '}';
    }
}
