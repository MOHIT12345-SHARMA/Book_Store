package repository;

import entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Integer> {

    // Find books by author
    List<Book> findByAuthor(String author);

    // Find books containing title keyword
    List<Book> findByTitleContainingIgnoreCase(String title);

    // Find books cheaper than given price
    List<Book> findByPriceLessThan(java.math.BigDecimal price);

    // Find books by category id
    List<Book> findByCategory_CategoryId(Integer categoryId);
}
