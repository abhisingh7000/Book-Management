package book_Management.Book_Management.controller;


import book_Management.Book_Management.model.Book;
import book_Management.Book_Management.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Objects;

@RestController
@RequestMapping("/books")
public class BookManagementController {
    @Autowired
    BookService bookService;
    @PostMapping("/new")
    public ResponseEntity<Book> createNewBook(@RequestBody Book book){
        Book savedBook = bookService.storeBook(book);
        return ResponseEntity.ok(savedBook);
    }

    @GetMapping("/get/{id}")
    public  ResponseEntity<Book> getBookById(@PathVariable("id") Long id){
        Book book = bookService.getBookById(id);
        if(Objects.isNull(book)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "The book with id " + id+"does not exist");
        }
    return  ResponseEntity.ok(book);
    }

    @PutMapping("/update/{id}")
    public  ResponseEntity<Book> updateBookById( @PathVariable Long id, @RequestBody Book book){
    Book updateBookById = bookService.updateBookById(id, book);
    if(Objects.isNull(book)){
        throw  new ResponseStatusException(HttpStatus.NOT_FOUND,"The Book with id "+ id+ "does not exist");
    }
    return   ResponseEntity.ok(updateBookById);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Book> deleteBookById(@PathVariable Long id){
        Book bookTobeDeleted = bookService.getBookById(id);
        bookService.deleteBookById(id);
        return ResponseEntity.ok(bookTobeDeleted);
    }
}
