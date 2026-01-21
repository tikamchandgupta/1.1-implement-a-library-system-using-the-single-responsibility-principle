package com.epam.campus;

import java.util.ArrayList;

public class User {
    private String id;
    private String name;
    private String Mobile;
    private ArrayList<Book> issuedBooks;
    
    public User(String id, String name, String mobile, ArrayList<Book> issuedBooks) {
        this.id = id;
        this.name = name;
        Mobile = mobile;
        this.issuedBooks = issuedBooks;
    }
    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getMobile() {
        return Mobile;
    }
    public ArrayList<Book> getIssuedBooks() {
        return issuedBooks;
    }
    public void setId(String id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setMobile(String mobile) {
        Mobile = mobile;
    }
    public void setIssuedBooks(ArrayList<Book> issuedBooks) {
        this.issuedBooks = issuedBooks;
    }
    public void addBook(Book book){
        System.out.println("Book issued successfully");
    }
    public void removeBook(Book book){
        System.out.println("Book removed Successfully");
    }
}
