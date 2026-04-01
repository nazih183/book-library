package com.library.book_library.service

import com.library.book_library.model.Book
import com.library.book_library.repository.BookRepository
import org.springframework.stereotype.Service


@Service
class BookService(private val repository: BookRepository) {

    //get all books:
    fun getAllBooks(): List<Book> {
        return repository.readBooks()
    }


    fun getByID(id: Int): Book? {
        val books = repository.readBooks()
        return books.find { it.id == id }
    }


    fun createBook(book: Book): Book {
        val books = repository.readBooks().toMutableList()
        books.add(book)
        repository.writeBooks(books)
        return book

    }


    fun deleteBook(id: Int): Book? {
        val books = repository.readBooks().toMutableList()
        val exists = books.find { it.id == id }
        if (exists != null) {
            books.remove(exists)
        }
        repository.writeBooks(books)
        return exists
    }


    fun updateBook(id: Int, newBook: Book): Book? {
        val books = repository.readBooks().toMutableList()
        val exists = books.find { it.id == id }
        if (exists != null) {
            books.remove(exists)
            books.add(newBook)
        } else {
            return null
        }
        repository.writeBooks(books)
        return newBook
    }
}
