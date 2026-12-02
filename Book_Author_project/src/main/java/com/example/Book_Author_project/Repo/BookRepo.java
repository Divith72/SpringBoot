package com.example.Book_Author_project.Repo;

import com.example.Book_Author_project.Model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepo extends JpaRepository<Book,Long> {
    List<Book> findByAuthorId(Long authorId);
}
