package com.epam.campus;
import java.util.ArrayList;
import java.util.List;

public class BookManager {
    ArrayList<Book> allBooks;
    ArrayList<Book> availableBooks;
    ArrayList<Book> issuedBooks;
    public static BookManager bookManager = new BookManager();
    private BookManager(){
        allBooks = new ArrayList<Book>();
        availableBooks = new ArrayList<>();
        issuedBooks = new ArrayList<>();
    }
    public static BookManager getInstance(){
        return bookManager;
    }
    public void addBook(Book book){
        allBooks.add(book);
        availableBooks.add(book);
        System.out.println("Book added successfully");
    }
    public boolean issueBook(Book book){
        if(!availableBooks.contains(book)){
            System.out.println("Book is not available to be issued");
            return false;
        }
        availableBooks.remove(book);
        issuedBooks.add(book);
        return true;
    }
    public boolean submitBook(Book book, User user){
        if(!issuedBooks.contains(book)){
            System.out.println("Book is not in the issued list");
            return false;
        }
        availableBooks.add(book);
        issuedBooks.remove(book);
        return true;
    }
}
