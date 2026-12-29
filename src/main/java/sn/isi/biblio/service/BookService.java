package sn.isi.biblio.service;

import sn.isi.biblio.dao.AuthorDao;
import sn.isi.biblio.dao.BookDao;
import sn.isi.biblio.dao.impl.AuthorDaoImpl;
import sn.isi.biblio.dao.impl.BookDaoImpl;
import sn.isi.biblio.model.Book;

public class BookService {
    private BookDao bookDao = new BookDaoImpl();
    private AuthorDao authorDao = new AuthorDaoImpl();

    public Book saveBook() {
        Book book =  Book.builder()
                .isbn("152")
                .title("Last_name")
                .publicationYear(2024)
                .publisher("Harmattan")
                .pageCount(200)
                .author(authorDao.getById(19))
                .build();
        return bookDao.create(book);
    }
}
