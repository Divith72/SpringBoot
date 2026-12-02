package com.example.Book_Author_project.Repo;

import com.example.Book_Author_project.Model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuthorRepo extends JpaRepository<Author,Long> {
    Author findByname(String username);
}
