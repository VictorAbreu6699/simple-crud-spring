package com.victor.crud_pizzaria.infrastructure.entitys.repository;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "addresses")
@Entity
public class Address {

    @id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(name = "street")
    private String street;

    @Column(name = "house_number")
    private String house_number;

    @Column(name = "zip_code")
    private String zip_code;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private Integer user_id;
}
