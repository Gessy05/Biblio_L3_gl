package sn.isi.biblio.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@Setter
@Getter
@Builder
public class Book {
    private int id;
    private String isbn;
    private String title;
    private int publicationYear;
    private String publisher;
    private int pageCount;
    private int totalCopies;
    private int availableCopies;
    private Category category;
    private Author author;


}
