package com.example.onetomany.Controller;

import com.example.onetomany.Service.Authoser;
import com.example.onetomany.model.Author;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class Authocon {
    @Autowired
    private Authoser authoser;

    @GetMapping("/get")
    public List<Author> getautho() {
        return authoser.getautho();
    }
    @PostMapping("/add")
    public Author addauthor(@RequestBody Author author){
        return authoser.addauthor(author);
    }
    @DeleteMapping("/delid/{id}")
    public String delauthor (@PathVariable Long id){
        return authoser.delauthor(id);
    }
    @PutMapping("/updateid/{id}")
    public Author updateauthor(@RequestBody Author author,@PathVariable Long id){
        return authoser.updateauthor(author,id);
    }
}
