package com.Adil.Library;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookRepository bookRepo;

    // Get all books
    @GetMapping
    public List<Book> getAllBooks() {
        return bookRepo.findAll();
    }

    // Add a book
    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return bookRepo.save(book);
    }

    // Delete a book
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable Long id) {
        if (bookRepo.existsById(id)) {
            bookRepo.deleteById(id);
            return "Book deleted successfully!";
        }
        return "Book not found!";
    }

    // Update availability
    @PutMapping("/{id}/availability")
    public String updateAvailability(@PathVariable Long id, @RequestParam boolean available) {
        if (bookRepo.existsById(id)) {
            Book book = bookRepo.findById(id).get();
            book.setAvailable(available);
            bookRepo.save(book);
            return "Availability updated!";
        }
        return "Book not found!";
    }
}