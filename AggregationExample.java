//Problem 1: Library and Books (Aggregation)

import java.util.ArrayList;

class Book {
    private String title;
    private String author;

    
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public void showBook() {
        System.out.println("Title: " + title + ", Author: " + author);
    }
}

class Library {
    private String name;
    private ArrayList<Book> books;

    public Library(String name) {
        this.name = name;
        books = new ArrayList<>();
    }

    public void addBook(Book b) {
        books.add(b);
    }

    public void showLibraryBooks() {
        System.out.println("\nLibrary: " + name);
        for (Book b : books) {
            b.showBook();
        }
    }
}

public class AggregationExample {
    public static void main(String[] args) {

        Book b1 = new Book("Fundamental Maths", "Prakash Goel");
        Book b2 = new Book("Humning Language", "John English");

       
        Library lib1 = new Library("City Library");
        Library lib2 = new Library("School Library");


        lib1.addBook(b1);
        lib1.addBook(b2);

        lib2.addBook(b1);  

        lib1.showLibraryBooks();
        lib2.showLibraryBooks();
    }
}
