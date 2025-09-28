package com.example.onetomany.Repository;

import com.example.onetomany.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepo extends JpaRepository<Book,Long> {
}
