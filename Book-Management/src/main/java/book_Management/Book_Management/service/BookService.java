package book_Management.Book_Management.service;

import book_Management.Book_Management.model.Book;
import book_Management.Book_Management.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class BookService {
    @Autowired
    BookRepository bookRepository;

    public Book storeBook(Book book) {
        return bookRepository.save(book);
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElseGet(null);
    }


    public Book updateBookById(Long id, Book book) {
        Book oldBook = bookRepository.findById(id).orElseGet(null);
        if(Objects.nonNull(oldBook)){
            oldBook.setAuthor(book.getAuthor());
            oldBook.setTitle(book.getTitle());
            oldBook.setCopiesSold(book.getCopiesSold());
            return bookRepository.save(oldBook);
        }
        return oldBook;
    }

    public void deleteBookById(Long id) {
        bookRepository.deleteById(id);
    }
}
