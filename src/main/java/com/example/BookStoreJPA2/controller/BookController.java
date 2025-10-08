package com.example.BookStoreJPA2.controller;

import com.example.BookStoreJPA2.model.Book;
import com.example.BookStoreJPA2.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/books2")
public class BookController {

    @Autowired
    BookService service;

    @PostMapping
    public ResponseEntity<Book> saveBook(@RequestBody Book book){
        return ResponseEntity.ok(service.save(book));
    }

    @GetMapping
    public ResponseEntity<Iterable<Book>> findAllBooks(){
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    private ResponseEntity<Optional<Book>> findBookById(@PathVariable Long id){
        return ResponseEntity.ok(service.findById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBookById(@PathVariable Long id){
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/available")
    public ResponseEntity<List<Book>> findAvailableBooks(){
        return ResponseEntity.ok(service.findByAvailableTrue());
    }

    @GetMapping("/title/{title}")
    public ResponseEntity<List<Book>> findBookByTitle(@PathVariable String title){
        return ResponseEntity.ok(service.findByTitle(title));
    }

    @GetMapping("/price/{price}")
    public ResponseEntity<List<Book>> findBooksByPriceLessThan(@PathVariable Double price){
        return ResponseEntity.ok(service.findbyPriceLessThan(price));
    }

    }

