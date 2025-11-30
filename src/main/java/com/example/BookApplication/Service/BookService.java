package com.example.BookApplication.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.BookApplication.Entity.Book;
import com.example.BookApplication.Repository.BookRepositoy;

@Service
public class BookService {

	@Autowired
	BookRepositoy bookRepositoy;

	public Book addBook(Book book) {
		return bookRepositoy.save(book);
	}

	public Book getBookByName(String name) {
		return bookRepositoy.findBookByTittle(name);
	}

	public Book updateBook(Book book) {
		return bookRepositoy.save(book);
	}

	public void deleteBook(Integer id) {
		bookRepositoy.deleteById(id);
	}

}
