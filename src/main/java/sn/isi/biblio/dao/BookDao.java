package sn.isi.biblio.dao;

import sn.isi.biblio.model.Book;

import java.util.List;
import java.util.Optional;

public interface BookDao extends GenericDao<Book>{
    List<Book> getAllByPublicationYear(int year);
    List<Book> search(String keyword);
    Optional<Book> findByIsbn(String isbn);
    List<Book> findByTitle( String keyword);

}
