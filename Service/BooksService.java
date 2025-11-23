package Service;

import Models.Books;
import DAO.book_db;

public class BooksService {
    private book_db book;

    public BooksService(){
        this.book = new book_db();
    }

    public boolean add_book(int id, String name, String author, String pub_co, int price){

        if (name == null || name.trim().isEmpty()){
            System.out.println("Name cannot be empty");
            return false;
        }
        if (author == null || author.trim().isEmpty()){
            System.out.println("author name cannot be empty");
            return false;
        }
        if (pub_co == null || pub_co.trim().isEmpty()){
            System.out.println("Publication company cannot be empty");
            return false;
        }
        
        Books b = new Books( id, name, author, pub_co, price);
        return book.add_book(b);
    }


    public Books findBookById(int id) {
        return book.findBookById(id);
    }
    
    public Books findBookByName(String name) {
        return book.findBookByName(name);
    }
    
    
}
