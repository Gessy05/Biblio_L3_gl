package sn.isi.biblio.model;
import lombok.*;

@ToString
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Student {
    private int id;
    private String student_number;
    private String last_name;
    private String first_name;
    private String email;
    private String program;
    private String level;

}