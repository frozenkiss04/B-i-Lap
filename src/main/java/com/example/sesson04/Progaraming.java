package com.example.sesson04;

import java.util.Scanner;

public class Progaraming {
    private Product[] products;
    private byte numOfProduct;
    private final int MAX = 100;

    public Progaraming() {
        products = new Product[MAX];
        numOfProduct = 0;
    }


    public boolean addProduct(Product product){
        if (numOfProduct>= MAX){
            System.out.println("danh sách đầy!");
            return false;
        }
        products[numOfProduct++] = product;
        return true;
    }
    public void display(){
        if(numOfProduct == 0){
            System.out.println("danh sách rỗng");
            return;
        }
        for(int i =0; i<numOfProduct;i++){
            System.out.println(products[i].toString());
        }
    }
    public Product findproduct(int id){
        for (int i=0; i<numOfProduct;i++){
            if(products[i].getId()==id){
                return products[i];
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Progaraming pr = new Progaraming();
        Scanner scanner = new Scanner(System.in);
        byte choice;
        do {
            System.out.println("\n====== PRODUCT MANAGEMENT MENU ======");
            System.out.println("1. Add Product");
            System.out.println("2. Display Products");
            System.out.println("3. Find Product by ID");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextByte();
            scanner.nextLine(); // bỏ dòng trống

            switch (choice) {
                case 1: // ADD
                    Product p = new Product();
                    p.input(); // nhập thông tin sản phẩm
                    if (pr.addProduct(p)) {
                        System.out.println(" Product added successfully!");
                    } else {
                        System.out.println(" Failed to add product (list full or duplicate ID)!");
                    }
                    break;

                case 2: // DISPLAY
                    System.out.println("\n--- List of Products ---");
                    pr.display();
                    break;

                case 3: // FIND
                    System.out.print("Enter product ID to find: ");
                    int id = scanner.nextInt();
                    Product found = pr.findproduct(id);
                    if (found != null) {
                        System.out.println(" Found: " + found);
                    } else {
                        System.out.println(" No product found with ID " + id);
                    }
                    break;

                case 0: // EXIT
                    System.out.println("👋 Exiting...");
                    break;

                default:
                    System.out.println("⚠ Invalid choice! Please enter 0–3.");
                    break;
            }
        } while (choice != 0);

        scanner.close();
    }
}
