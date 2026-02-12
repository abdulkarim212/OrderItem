package com.example.interviewdemo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Entity
@Data
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name wajib diisi")
    private String name;

    @NotNull(message = "Price wajib diisi")
    @Positive(message = "Price harus lebih dari 0")
    private Integer price;
}
