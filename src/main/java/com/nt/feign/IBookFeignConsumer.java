package com.nt.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.nt.model.Book;

@FeignClient("Book-Service")
public interface IBookFeignConsumer {

	@GetMapping("/book/all")
	public List<Book> findAllBooks();
	
	@GetMapping("/book/get/{id}")
	public Book getBookById(@PathVariable int id);
	
	@PostMapping("/book/add")
	public String addBook(@RequestBody Book book);
}
