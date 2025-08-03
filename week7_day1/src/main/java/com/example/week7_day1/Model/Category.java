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
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(columnDefinition = "int not null")
    private Integer id;


    @Column(columnDefinition = "varchar(50) not null")
    @Size(min = 4 ,message = "Name have to be more than 3 length long")
    @NotEmpty(message = "Name must not be empty")
    private String name;






}
