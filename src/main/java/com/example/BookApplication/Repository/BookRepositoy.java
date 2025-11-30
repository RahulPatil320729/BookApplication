package com.example.BookApplication.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.BookApplication.Entity.Book;

public interface BookRepositoy extends JpaRepository<Book, Integer>{
	
	public Book findBookByTittle(String tittle);

}
