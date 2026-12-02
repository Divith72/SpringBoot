package com.example.Book_Author_project.Service;

import com.example.Book_Author_project.Model.Author;
import com.example.Book_Author_project.Model.UserPrinciple;
import com.example.Book_Author_project.Repo.AuthorRepo;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailService implements UserDetailsService {
    @Autowired
    AuthorRepo authorRepo;
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Author author =authorRepo.findByname(username);
        if(author==null){
            throw new UsernameNotFoundException(username);
        }else{
            return new UserPrinciple(author);
        }
    }
}
