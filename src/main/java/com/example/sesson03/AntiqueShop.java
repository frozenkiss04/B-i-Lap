package com.example.sesson03;

import java.util.Scanner;

public class AntiqueShop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ItemList itemList = new ItemList();  // danh sách chứa các Item
        byte choice = 0;

        do {
            System.out.println("\n========= ANTIQUE SHOP MANAGEMENT =========");
            System.out.println("1. Add a new Vase");
            System.out.println("2. Add a new Statue");
            System.out.println("3. Add a new Painting");
            System.out.println("4. Display all items");
            System.out.println("5. Find the items by the creator");
            System.out.println("6. Display the list of vase items");
            System.out.println("7. Quit");
            System.out.print("👉 Input your choice: ");

            choice = sc.nextByte();
            sc.nextLine(); // bỏ dòng trống sau khi nhập số

            switch (choice) {
                case 1: {
                    vase item = new vase();
                    item.input();
                    if (itemList.addItem(item)) {
                        System.out.println("✅ Vase added!");
                    }
                    break;
                }

                case 2: {
                    Statue item = new Statue();
                    item.input();
                    if (itemList.addItem(item)) {
                        System.out.println("✅ Statue added!");
                    }
                    break;
                }

                case 3: {
                    Painting item = new Painting();
                    item.input();
                    if (itemList.addItem(item)) {
                        System.out.println("✅ Painting added!");
                    }
                    break;
                }

                case 4: {
                    System.out.println("\n--- List of All Items ---");
                    itemList.displayAll();
                    break;
                }

                case 5: {
                    System.out.print("Enter creator name: ");
                    String creator = sc.nextLine();
                    Item found = itemList.findItem(creator);
                    if (found != null) {
                        System.out.println("✅ Found: " + found);
                    } else {
                        System.out.println("❌ No item found with creator " + creator);
                    }
                    break;
                }

                case 6: {
                    System.out.println("\n--- List of Vase Items ---");
                    itemList.displayItemsByType("Vase");
                    break;
                }

                case 7: {
                    System.out.println("👋 Exiting... Goodbye!");
                    break;
                }

                default:
                    System.out.println("❌ Invalid choice! Please choose 1–7.");
            }

        } while (choice != 7);
    }
}
