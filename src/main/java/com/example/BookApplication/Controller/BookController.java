package com.example.BookApplication.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.BookApplication.Entity.Book;
import com.example.BookApplication.Service.BookService;

@RestController
@RequestMapping("/book/v1")
public class BookController {

	private final BookService bookService;

	@Autowired
	public BookController(BookService bookService) {
		this.bookService = bookService;
	}

	@PostMapping("/addBook")
	public ResponseEntity<Book> addBook(@RequestBody Book book) {
		Book saveBoook = bookService.addBook(book);
		return ResponseEntity.ok(saveBoook);
	}
	
	@PutMapping("/updateBook")
	public ResponseEntity<Book> updateBook(@RequestBody Book book){
		Book updatedBook = bookService.updateBook(book);
		return ResponseEntity.ok(updatedBook);
	}
	
	@GetMapping("/getBook/{bookName}")
	public ResponseEntity<Book> getBookByName(@PathVariable("bookName") String name){
		final Book bookByName =  bookService.getBookByName(name);
		return ResponseEntity.ok(bookByName);
	}
	
	@DeleteMapping("/deleteBook/{id}")
	public ResponseEntity<Book> deleteBook(@PathVariable("id") Integer id){
		bookService.deleteBook(id);
		return ResponseEntity.ok().build();
	}
	
}
