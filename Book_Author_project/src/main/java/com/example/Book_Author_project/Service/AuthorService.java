package com.example.Book_Author_project.Service;

import com.example.Book_Author_project.Model.Author;
import com.example.Book_Author_project.Repo.AuthorRepo;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AuthorService {

    @Autowired
    AuthorRepo authorRepo;

    public List<Author> getAllAuthors() {
        return authorRepo.findAll();
    }

    public Optional<Author> getAuthorById(Long id) {
        return authorRepo.findById(id);
    }

    public Author createAuthor(Author author) {
        return authorRepo.save(author);
    }

    public Author updateAuthor(Long id, Author authorDetails) {
        Author author = authorRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not found with id: " + id));
        author.setName(authorDetails.getName());
        author.setEmail(authorDetails.getEmail());
        return authorRepo.save(author);
    }

    public void deleteAuthor(Long id) {
        authorRepo.deleteById(id);
    }
}