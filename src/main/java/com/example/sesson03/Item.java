package com.example.sesson03;

import java.util.HashSet;
import java.util.Scanner;

public class Item {
    protected String id;
    protected int value;
    protected String creator;

    private static HashSet<String> useids = new HashSet<>();

    public Item(String id, int value, String creator) {
        this.id = id;
        this.value = value;
        this.creator = creator;
    }

    public Item() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if(id == null || id.trim().isEmpty()){
            throw new IllegalArgumentException("ID không được bỏ trống!");
        }
        this.id=id.trim();
        if(useids.contains(id)){
            throw new RuntimeException("Không đc nhập trùng ID!");
        }
        this.id=id;
        useids.add(id);
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        if(value<0){
            throw new IllegalArgumentException("Giá phải lơ hơn 0");
        }
        this.value = value;
    }

    public String getCreator() {
        return creator;
    }

    public void setCreator(String creator) {
            if(creator == null || creator.trim().isEmpty()){
                throw new IllegalArgumentException("Nhà sx không được bỏ trống!");
            }
        this.creator = creator.trim();
    }
    public void intput(){
        Scanner sc = new Scanner(System.in);
        while (true) {
            try {
                System.out.println("Nhập ID:");
                String id = sc.nextLine();
                setId(id);
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        while (true) {
            try {
                System.out.println("nhập values:");
                int values = Integer.parseInt(sc.nextLine());
                setValue(values);
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
        while (true) {
            try {
                System.out.println("nhập creator:");
                String creator = sc.nextLine();
                setCreator(creator);
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
    @Override
    public String toString(){
        return String.format("id:%s | value:%d |creator:%s",id,value,creator);
    }
}

