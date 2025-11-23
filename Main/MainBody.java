package Main;

import Service.BooksService;
import java.util.Scanner;
import Models.Books;


public class MainBody {

    Scanner all = new Scanner(System.in);
    BooksService service = new BooksService();

    public void books() {
        System.out.println("What Operation do you want to perform with books: ");
        System.out.println("1. Add Book");
        System.out.println("2. Find Book");
        System.out.print("Choice: ");
        int choice = all.nextInt();
        all.nextLine();

        switch (choice) {
            case 1:
                String name, author, pub_co;
                int price;

                System.out.println("----------------------------");
                System.out.println("\t\tAdd Details: ");

                System.out.print("1. Name: ");
                name = all.nextLine();

                System.out.print("2. Author: ");
                author = all.nextLine();

                System.out.print("3. Publication company: ");
                pub_co = all.nextLine();

                System.out.print("4. Price: ");
                price = all.nextInt();

                // id is auto_increment in DB, so we can pass 0 or ignore it
                boolean add = service.add_book(0, name, author, pub_co, price);

                if (add) {
                    System.out.println("Book inserted successfully!");
                } else {
                    System.out.println("Failed to insert book.");
                }
                break;

                case 2:
                System.out.println("----------------------------");
                System.out.println("1. FIND book by name : ");
                System.out.println("2. FIND book by id: ");
                System.out.print("Choice: ");
                int find = all.nextInt();
                all.nextLine();  // clear buffer
            
                if (find == 1) {
                    System.out.print(" Enter name : ");
                    String b_name = all.nextLine();
            
                    Books found = service.findBookByName(b_name);
            
                    if (found != null) {
                        System.out.println("Book found:");
                        System.out.println(found);   // calls toString()
                    } else {
                        System.out.println("No book found with that name.");
                    }
            
                } else if (find == 2) {
                    System.out.print(" Enter id : ");
                    int b_id = all.nextInt();
            
                    Books found = service.findBookById(b_id);
            
                    if (found != null) {
                        System.out.println("Book found:");
                        System.out.println(found);
                    } else {
                        System.out.println("No book found with that id.");
                    }
            
                } else {
                    System.out.println("Invalid operation");
                }
            
                break;
            

            default:
                System.out.println("Invalid choice");
        }
    }

    public static void main(String[] Args) {

        int choice;
        MainBody app = new MainBody();
        Scanner sc = new Scanner(System.in);

        System.out.println("\t\tLibrary Management System");
        System.out.println("What Operation do you want to perform: ");
        System.out.println("1. Books");
        System.out.println("2. Authors");
        System.out.print("Choice: ");
        choice = sc.nextInt();

        switch (choice) {
            case 1:
                app.books();
                break;

            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}
