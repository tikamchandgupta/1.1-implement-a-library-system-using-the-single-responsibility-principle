package com.epam.campus.services;

import com.epam.campus.Book;
import com.epam.campus.BookManager;
import com.epam.campus.User;
import com.epam.campus.UserManager;

public class bookIssueFunctionality {
    BookManager bookManager = BookManager.getInstance();
    UserManager userManager = UserManager.getInstance();
    public void issueBook(Book book, User user){
        if(!bookManager.issueBook(book)) return;
        userManager.issueBookToUser(book, user);
        System.out.println("Book issuing operation completed");
    }
}
