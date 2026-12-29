package sn.isi.biblio.model;

import lombok.*;

@ToString
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Builder
public class Author {
    private int id;
    private String lastName;
    private String firstName;
    private String nationality;


}
