package com.example.week7_day1.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Product {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(columnDefinition = "int auto_increment ")
    private Integer id;


    @Column(columnDefinition = "varchar(30) not null")
    @NotEmpty(message = "Name must be not empty")
    @Size(min = 4 , message = "Name have to be more than 3 length long")
    private String name;

    @Column(columnDefinition = "double not null")
    @NotNull(message = "Price must not be empty")
    @Min(0)
    private Double price;


    @Column(columnDefinition = "varchar(50) not null")
    @NotEmpty(message = "Category Id must not be empty")
    private String categoryId;


    @Column(columnDefinition = "int not null default 0")
    private int soldCount = 0;



}
