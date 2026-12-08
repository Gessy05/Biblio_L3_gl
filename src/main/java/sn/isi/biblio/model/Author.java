package sn.isi.biblio.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@Setter
@Getter
@Builder
public class Author {
    private int id;
    private String lastName;
    private String firstName;
    private String nationality;


}
