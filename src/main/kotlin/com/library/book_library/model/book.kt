package com.library.book_library.model

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement


@JacksonXmlRootElement(localName = "Book")
data class Book(
    @JacksonXmlProperty(localName = "id")
    val id: Int,
    @JacksonXmlProperty(localName = "name")
    val name: String,
    @JacksonXmlProperty(localName = "author")
    val author: String,
    @JacksonXmlProperty(localName = "price")
    val price: Double
)

