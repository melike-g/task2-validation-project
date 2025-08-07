package com.example.task2validation.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity // Bu sınıfın bir JPA Entity olduğunu belirtir
@Table(name = "products") // Veritabanındaki tablo adını belirtir
@Getter // Lombok ile getter metodlarını otomatik oluşturur
@Setter // Lombok ile setter metodlarını otomatik oluşturur
public class Product {

    @Id // Birincil anahtar olduğunu belirtir
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Otomatik artan bir ID olduğunu belirtir
    private Long id;

    private String name;

    private double price;
}