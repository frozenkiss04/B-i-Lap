package com.example.model;

public class Book {
    String title;
    String author;
    int year;

    public Book(String title, String author, int year){
        this.title= title;
        this.author = author;
        this.year= year;
    }
    public static void displayBookInfo(Book book) {
        System.out.println("===== Thông tin sách =====");
        System.out.println("Tiêu đề: " + book.title);
        System.out.println("Tác giả: " + book.author);
        System.out.println("Năm xuất bản: " + book.year);
    }
    public static void main(String[] args) {

        Book myBook = new Book("Đắc nhân tâm", "Frozenkiss", 2025);


        displayBookInfo(myBook);
    }

}
