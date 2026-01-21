package com.epam.campus;
import java.util.ArrayList;
import java.util.List;

public class UserManager {
    private List<User> Users = new ArrayList<>();
    public static UserManager userManager = new UserManager();
    private UserManager(){}
    public static UserManager getInstance(){
        return userManager;
    }
    public void addUser(User user){
        Users.add(user);
        System.out.println("User added successfully");
    }
    public boolean issueBookToUser(Book book, User user){
        user.addBook(book);
        System.out.println("Book added successfully");
        return true;
    }
    public boolean submitBook(Book book, User user){
        ArrayList<Book> books = user.getIssuedBooks();
        boolean check = false;
        for(int i=0; i<books.size(); i++){
            if(books.get(i) == book){
                check = true;
                break;
            }
        }
        if(!check){
            System.out.println("No such book issued to this Student");
            return false;
        }
        user.removeBook(book);
        return true;
    }
}
