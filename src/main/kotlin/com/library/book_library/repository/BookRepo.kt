package com.library.book_library.repository

import com.fasterxml.jackson.dataformat.xml.XmlMapper
import com.fasterxml.jackson.module.kotlin.readValue
import com.library.book_library.model.Book
import org.springframework.stereotype.Component
import java.io.File

@Component
class BookRepository {

    val filepath = File("data/books.xml")

    fun readBooks(): List<Book> {
        if (!filepath.exists()) {
            return listOf()
        }
        val mapper = XmlMapper()
        val books = mapper.readValue<List<Book>>(filepath)
        return books
    }

    fun writeBooks(booksW: List<Book>) {
        val mapper = XmlMapper()
        filepath.parentFile?.mkdirs()
        mapper.writeValue(filepath, booksW)
    }
}