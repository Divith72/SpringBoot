package com.example.Book_Author_project.Model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Book {

    @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     Long id;
     String title;
     boolean isAvailable;
     double price;
     int publishedYear;

    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Book> books;

    public Book() {
    }

    public Book(Long id, String title, boolean isboolean, double price, int publishedYear) {
        this.id = id;
        this.title = title;
        this.isAvailable = isAvailable;
        this.price = price;
        this.publishedYear = publishedYear;
    }


    public void setAuthor(Author author) {
        
    }

    public void setisAvailable(boolean available) {
        
    }
}
