package com.example.BookStoreJPA2.repository;

import com.example.BookStoreJPA2.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findByAvailableTrue();
    List<Book> findByTitle(String title);
    List<Book> findByPriceLessThan(Double price);

}
