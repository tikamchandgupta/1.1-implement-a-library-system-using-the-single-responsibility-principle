package com.epam.campus;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import com.epam.campus.services.*;
/**
 * Hello world!
 */
public class App {
    public static void main(String[] args){
        BookManager bookManager = BookManager.getInstance();
        UserManager userManager = UserManager.getInstance();
        bookIssueFunctionality bookIssueFunctionality = new bookIssueFunctionality();
        bookSubmisstionFunctionality bookSubmisstionFunctionality = new bookSubmisstionFunctionality();
        User user1 = new User("2", "adf", "9999999999", new ArrayList<Book>());
        userManager.addUser(user1);
        bookManager.addBook(new Book("1", "adf", "djfk"));
        bookManager.addBook(new Book("1", "adf", "djfk"));
        bookIssueFunctionality.issueBook(new Book("1", "adf", "djfk"), user1);
        bookSubmisstionFunctionality.submitBook(new Book("1", "adf", "djfk"), user1);

    }
}
