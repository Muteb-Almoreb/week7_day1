package com.example.week7_day1.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class MerchantStock {



//    4- Create MerchantStock Class:
//            • id (must not be empty).
//            • productid (must not be empty).
//            • merchantid (must not be empty).
//            • stock (must not be empty, have to be more than 10 at start).

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(columnDefinition = "int auto_increment")
    private Integer id;


    @Column(columnDefinition = "int not null")
    @NotNull(message = "Product Id must not be null")
    private Integer productId;

    @Column(columnDefinition = "int not null")
    @NotNull(message = "Merchant Id must not be null")
    private Integer merchantId;

    @Column(columnDefinition = "int not null")
    @NotNull(message = "Stock must be not empty")
    @Min(value = 11 , message = "Stock must be more than 10")
    private int stock;



}
