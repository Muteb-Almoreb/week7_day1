package com.example.week7_day1.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Merchant {



//    3- Create Merchant Class:
//            • id (must not be empty).
//            • name (must not be empty, have to be more than 3 length long).

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(columnDefinition = "int auto_increment")
    private Integer id;


    @Column(columnDefinition = "varchar(50) not null")
    @NotEmpty(message = "Name must be not empty")
    @Size(min = 4 , message = "have to be more than 3 length long")
    private String name;


}
