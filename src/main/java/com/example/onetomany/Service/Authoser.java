package com.example.onetomany.Service;

import com.example.onetomany.Repository.AuthorRepository;
import com.example.onetomany.model.Author;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class Authoser {
    @Autowired
    private AuthorRepository authorRepository;

    public List<Author> getautho() {
        return authorRepository.findAll();
    }

    public Author addauthor(Author author) {
        return authorRepository.save(author);
    }

    public String delauthor(Long id) {
        authorRepository.deleteById(id);
        return "delete successfull";

    }

    public Author updateauthor(Author author, Long id) {
        Optional<Author> a = authorRepository.findById(id);
        if (a.isPresent()) {
            Author get = a.get();

            get.setName(author.getName());
            get.setBooks((author.getBooks()));

            return authorRepository.save(get);
        }

        return null;
    }
}
