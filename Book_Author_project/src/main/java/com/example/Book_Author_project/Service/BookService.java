package com.example.Book_Author_project.Service;

import com.example.Book_Author_project.Model.Author;
import com.example.Book_Author_project.Model.Book;
import com.example.Book_Author_project.Repo.AuthorRepo;
import com.example.Book_Author_project.Repo.BookRepo;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    BookRepo bookRepo;

    @Autowired
    AuthorRepo authorRepo;

    public List<Book> getAllBooks() {
        return bookRepo.findAll();
    }

    public Optional<Book> getBookById(Long id) {
        return bookRepo.findById(id);
    }

    public List<Book> getBooksByAuthor(Long authorId) {
        return bookRepo.findByAuthorId(authorId);
    }

    public Book createBook(Long authorId, Book book) {
        Author author = authorRepo.findById(authorId)
                .orElseThrow(() -> new RuntimeException("Author not found with id: " + authorId));
        book.setAuthor(author);
        return bookRepo.save(book);
    }

    public Book updateBook(Long id, Book bookDetails) {
        Book book = bookRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
        book.setTitle(bookDetails.getTitle());
        book.setisAvailable(bookDetails.isAvailable());
        book.setPrice(bookDetails.getPrice());
        book.setPublishedYear(bookDetails.getPublishedYear());
        return bookRepo.save(book);
    }

    public void deleteBook(Long id) {
        bookRepo.deleteById(id);
    }
}