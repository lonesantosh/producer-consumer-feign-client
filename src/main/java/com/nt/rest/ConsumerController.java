package com.nt.rest;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.feign.IBookFeignConsumer;
import com.nt.model.Book;

@RestController
@RequestMapping("/college")
public class ConsumerController {

	@Autowired
	private IBookFeignConsumer client;

	 @PostMapping("/add-book")
	    public String addBook(@RequestBody Book book) {
	        return client.addBook(book);
	    }
	
	@GetMapping("/all")
	public List<Book> findAll(){
		
		List<Book> list=client.findAllBooks();
		return list;
	}
	
	 @GetMapping("/book/{id}")//localhost:4042/book/get/2
	    public Book getBook(@PathVariable int id) {
	        return client.getBookById(id);
	    }
	
}
