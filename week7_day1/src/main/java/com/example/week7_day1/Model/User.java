package com.example.week7_day1.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "users")
    public class User {

//    • id (must not be empty).
//            • username (must not be empty, have to be more than 5 length long).
//            • password (must not be empty, have to be more than 6 length long, must have
//characters and digits).
//            • email (must not be empty, must be valid email).
//            • role (must not be empty, have to be in ( “Admin”,”Customer”)).
//            • balance (must not be empty, have to be positive).

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(columnDefinition = "int auto_increment")
        private Integer id;


        @Column(columnDefinition = "varchar(100) unique")
        @NotEmpty(message = "UserName must not be empty")
        private String username;



        @Column(columnDefinition = "varchar(100) not null")
        @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{7,}$",
                message = "Password must be at least 7 characters long and contain letters and digits"
        )
        @NotEmpty(message = "Password must not be empty")
        private String password;

        @NotEmpty(message = "Email must not be empty")
        @Email(message = "The Email must be correct")
        private String email;

        @NotEmpty(message = "Role must not be empty")
        @Pattern(regexp = "^(?i)Admin|Customer$" , message = " admin or customer")
        private String role;


    @Column(columnDefinition = "double not null")
    @NotNull(message = "Balance must not be empty")
        @DecimalMin(value = "0",message = "Balance must be positive or zero")
        private Double balance;


        @Column(columnDefinition = "boolean not null default false")
        private Boolean hasPurchased = false;


        @Column(columnDefinition = "varchar(100)")
        private String lastPurchasedProductId;

        @Column(columnDefinition = "boolean  not null default false")
        private boolean isReturned = false;

        @Column(columnDefinition = "int not null default 0")
        private int purchaseCount = 0;


        @Column(columnDefinition = "boolean not null default false")
        private boolean hasReceivedGift = false;





    }


