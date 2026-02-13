package Controller;

import entity.Book;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import service.BookService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    // CREATE BOOK
    @PostMapping
    public ResponseEntity<Book> createBook(@Valid @RequestBody Book book) {
        return ResponseEntity.ok(bookService.createBook(book));
    }

    // GET ALL BOOKS
    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    // GET BOOK BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Integer id) {
        return ResponseEntity.ok(bookService.getBookById(id));
    }

    // UPDATE BOOK
    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(
            @PathVariable Integer id,
            @Valid @RequestBody Book book) {

        return ResponseEntity.ok(bookService.updateBook(id, book));
    }

    // DELETE BOOK
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable Integer id) {
        bookService.deleteBook(id);
        return ResponseEntity.ok("Book deleted successfully");
    }

    // SEARCH BY AUTHOR
    @GetMapping("/author/{author}")
    public ResponseEntity<List<Book>> getByAuthor(@PathVariable String author) {
        return ResponseEntity.ok(bookService.getBooksByAuthor(author));
    }

    // SEARCH BY TITLE
    @GetMapping("/search")
    public ResponseEntity<List<Book>> searchByTitle(
            @RequestParam String title) {

        return ResponseEntity.ok(bookService.searchByTitle(title));
    }

    // FILTER BY PRICE
    @GetMapping("/price")
    public ResponseEntity<List<Book>> getCheaperThan(
            @RequestParam BigDecimal price) {

        return ResponseEntity.ok(bookService.getBooksCheaperThan(price));
    }

    // FILTER BY CATEGORY
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<Book>> getByCategory(
            @PathVariable Integer categoryId) {

        return ResponseEntity.ok(bookService.getBooksByCategory(categoryId));
    }
}
