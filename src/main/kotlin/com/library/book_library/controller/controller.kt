package com.library.book_library.controller

import com.library.book_library.model.Book
import com.library.book_library.service.BookService
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/books")
class BookController(private val service: BookService) {
    @GetMapping
    fun getAllBooks(): List<Book> {
        return service.getAllBooks()
    }

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Int): Book? {
        return service.getByID(id)
    }

    @PostMapping
    fun createBook(@RequestBody book: Book): Book {
        return service.createBook(book)
    }

    @DeleteMapping("/{id}")
    fun deleteBook(@PathVariable id: Int): Book? {
        return service.deleteBook(id)
    }


    @PutMapping("/{id}")
    fun updateBook(@PathVariable id: Int, @RequestBody newBook: Book): Book? {
        return service.updateBook(id, newBook)
    }

}