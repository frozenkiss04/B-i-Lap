package com.example.sesson03;

import java.util.Scanner;

public class Painting extends Item{
    private int height;
    private int width;
    private boolean isWaterColor;
    private boolean isFramed;

    public Painting(String id, int value, String creator, int height, int width, boolean isWaterColor, boolean isFramed) {
        super(id, value, creator);
        this.height = height;
        this.width = width;
        this.isWaterColor = isWaterColor;
        this.isFramed = isFramed;
    }

    public Painting() {
        super();
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public boolean isWaterColor() {
        return isWaterColor;
    }

    public void setWaterColor(boolean waterColor) {
        isWaterColor = waterColor;
    }

    public boolean isFramed() {
        return isFramed;
    }

    public void setFramed(boolean framed) {
        isFramed = framed;
    }

    public void input(){
        super.intput();
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Enter height (>0): ");
                setHeight(Integer.parseInt(sc.nextLine()));
                break;
            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid number!");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        while (true) {
            try {
                System.out.print("Enter width (>0): ");
                setWidth(Integer.parseInt(sc.nextLine()));
                break;
            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid number!");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        System.out.print("Is watercolor (true/false): ");
        this.isWaterColor = Boolean.parseBoolean(sc.nextLine());

        System.out.print("Is framed (true/false): ");
        this.isFramed = Boolean.parseBoolean(sc.nextLine());
    }

    @Override
    public String toString() {
        return "Painting{" +
                "height=" + height +
                ", width=" + width +
                ", isWaterColor=" + isWaterColor +
                ", isFramed=" + isFramed +
                '}';
    }
}
