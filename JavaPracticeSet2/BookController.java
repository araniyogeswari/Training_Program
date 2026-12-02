
package com.example.welcomeapi;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class BookController {

    List<Book> books = new ArrayList<>();

    public BookController() {
        books.add(new Book(101, "Java Programming", "James Gosling", 450));
        books.add(new Book(102, "Python Basics", "Guido van Rossum", 350));
        books.add(new Book(103, "Spring Boot Guide", "Craig Walls", 550));
        books.add(new Book(104, "Data Structures", "Mark Allen Weiss", 400));
    }

    @GetMapping("/books")
    public List<Book> getAllBooks() {
        return books;
    }

    @GetMapping("/books/{id}")
    public ResponseEntity<?> getBookById(@PathVariable int id) {
        for (Book book : books) {
            if (book.getBookId() == id) {
                return ResponseEntity.ok(book);
            }
        }

        return ResponseEntity.status(404).body("Book not found");
    }

    @GetMapping("/books/search")
    public List<Book> searchByAuthor(@RequestParam String author) {
        List<Book> result = new ArrayList<>();

        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                result.add(book);
            }
        }

        return result;
    }

    @PostMapping("/books")
    public String addBook(@RequestBody Book book) {
        books.add(book);
        return "Book added successfully";
    }

    @PutMapping("/books/{id}")
    public ResponseEntity<String> updateBook(
            @PathVariable int id,
            @RequestBody Book updatedBook) {

        for (Book book : books) {
            if (book.getBookId() == id) {
                book.setTitle(updatedBook.getTitle());
                book.setAuthor(updatedBook.getAuthor());
                book.setPrice(updatedBook.getPrice());

                return ResponseEntity.ok("Book updated successfully");
            }
        }

        return ResponseEntity.status(404).body("Book not found");
    }

    @DeleteMapping("/books/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable int id) {

        boolean removed = books.removeIf(book -> book.getBookId() == id);

        if (removed) {
            return ResponseEntity.ok("Book deleted successfully");
        }

        return ResponseEntity.status(404).body("Book not found");
    }
}
