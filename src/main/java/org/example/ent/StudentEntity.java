package org.example.ent;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.util.Date;

@Entity  /// refers to the table entities
@Table(name="student")
@Getter
@Setter

@AllArgsConstructor
@ToString
@NoArgsConstructor
public class StudentEntity {
    @Id
    int studentid;
    @Column
    String fname;
    String lname;
    Date dob;

}
