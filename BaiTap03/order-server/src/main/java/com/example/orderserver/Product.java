package com.example.orderserver;

public record Product(Long id, String name, Double price, Integer stockQuantity) {
}
