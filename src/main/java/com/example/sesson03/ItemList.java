package com.example.sesson03;

public class ItemList {
    private Item[] list;
    private int numOfItem;
    private final int MAX = 100;

    // Constructor
    public ItemList() {
        list = new Item[MAX];
        numOfItem = 0;
    }

    // Thêm 1 Item vào danh sách
    public boolean addItem(Item item) {
        if (numOfItem >= MAX) {
            System.out.println("❌ Danh sách đã đầy!");
            return false;
        }
        list[numOfItem++] = item;
        return true;
    }

    // Hiển thị toàn bộ Item
    public void displayAll() {
        if (numOfItem == 0) {
            System.out.println("❌ Danh sách trống!");
            return;
        }
        for (int i = 0; i < numOfItem; i++) {
            System.out.println(list[i].toString());
        }
    }

    // Tìm Item theo creator
    public Item findItem(String creator) {
        for (int i = 0; i < numOfItem; i++) {
            if (list[i].getCreator().equalsIgnoreCase(creator)) {
                return list[i];
            }
        }
        return null; // Không tìm thấy
    }

    // Hiển thị Item theo loại (type)
    public void displayItemsByType(String type) {
        boolean found = false;
        for (int i = 0; i < numOfItem; i++) {
            if (list[i].getClass().getSimpleName().equalsIgnoreCase(type)) {
                System.out.println(list[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("❌ Không tìm thấy loại " + type);
        }
    }
}
