package com.epam.campus.services;

import com.epam.campus.Book;
import com.epam.campus.BookManager;
import com.epam.campus.User;
import com.epam.campus.UserManager;

public class bookSubmisstionFunctionality {
    BookManager bookManager = BookManager.getInstance();
    UserManager userManager = UserManager.getInstance();
    public void submitBook(Book book, User user){
        if(!(bookManager.submitBook(book,user))) return;
        userManager.submitBook(book, user);
        System.out.println("Book issuing operation completed");
    }
}
