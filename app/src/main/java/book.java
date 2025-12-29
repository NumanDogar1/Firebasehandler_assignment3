package com.example.firebasehandlerassignment;

public class book {
    public String id, title, author, isbn, userId;
    public int year;

    public book() {}  // Required for Firebase

    public book(String id, String title, String author, String isbn, int year, String userId) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.year = year;
        this.userId = userId;
    }
}
