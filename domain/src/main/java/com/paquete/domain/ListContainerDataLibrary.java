package com.paquete.domain;

import java.util.List;

public interface ListContainerDataLibrary {
    List<Book> getBooks();
    List<Author> getAuthors();
    List<User> getUsers();

    void setAuthorBooks(Author author,List<Book> books);
    void getBookList();
    void getAuthorList();
    void getUserList();
}
