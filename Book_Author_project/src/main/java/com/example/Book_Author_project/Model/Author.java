package com.example.Book_Author_project.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String name;
    String email;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", nullable = false)
    @JsonBackReference
    Author author;

    public Author() {

    }

    public Author(String name,String email) {
        this.name = name;
        this.email = email;
    }

    public Author(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }


}
