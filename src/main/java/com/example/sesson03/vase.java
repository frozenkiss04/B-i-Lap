package com.example.sesson03;

import java.util.Scanner;

public class vase extends Item{
    private int height;
    private String material;


    public vase(String id, int value, String creator) {
        super(id, value, creator);
        this.height= height;
        this.material = material;
    }

    public vase() {
        super();
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        if(height<=0 && height>=2000){
            throw new IllegalArgumentException("Nhập trong khoảng từ 0 đến 2000");
        }
        this.height = height;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        if(material== null || material.trim().isEmpty()){
            throw new IllegalArgumentException("Không đc để trống!");
        }
        this.material = material.trim();
    }
    public void input(){
        super.intput();
        Scanner sc = new Scanner(System.in);
        while (true) {
            try {
                System.out.println("Nhập chiều cao:");
                int heigth = Integer.parseInt(sc.nextLine());
                setHeight(heigth);
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        while (true) {
            try {
                System.out.println("nhâp chất liệu:");
                String material = sc.nextLine();
                setMaterial(material);
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    @Override
    public String toString() {
        return "vase{" +
                "height=" + height +
                ", material='" + material + '\'' +
                '}';
    }
}
