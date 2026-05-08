package com.onlinebakery.bakery.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Cake {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cakeName;

    private String flavor;

    private double price;

    private String imageUrl;

    private String description;
}