package com.example.BookStoreJPA2.service;

import com.example.BookStoreJPA2.model.Book;
import com.example.BookStoreJPA2.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    BookRepository repository;

    public Book save(Book book) {
        if (book.getBookDetails() != null) {
            book.getBookDetails().setBook(book);
        }
        return repository.save(book);
    }

    public Iterable<Book> findAll(){
        return repository.findAll();
    }

    public Optional<Book> findById(Long id){
        return repository.findById(id);
    }

    public void deleteById(Long id){
        repository.deleteById(id);
    }

    public List<Book> findByAvailableTrue(){
        return repository.findByAvailableTrue();
    }

    public List<Book> findByTitle(String title){
        return repository.findByTitle(title);
    }

    public List<Book> findbyPriceLessThan(Double price){
        return repository.findByPriceLessThan(price);
    }
}

