package com.example.product.repository;

import com.example.product.Product;
import java.util.List;
import java.util.Optional;
import java.util.Collections;
import java.util.stream.Collectors;
import java.util.ArrayList;

/**
 * TODO: Implement an in-memory repository containing at least seven products.
 * Include several categories and both available and unavailable products.
 *
 * After completing product.proto, import the generated Product message and
 * implement the methods below.
 */
public class ProductRepository {

    // TODO: Store products in an appropriate collection.
    private final List<Product> products = new ArrayList<>();

    public ProductRepository() {
        products.add(Product.newBuilder()
                .setProductId(101)
                .setName("Wireless Mechanical Keyboard")
                .setDescription("Compact 75% mechanical keyboard with hot-swappable tactile switches")
                .setPrice(119.99)
                .setAvailable(true)
                .setCategory("Electronics")
                .setRating(4.8f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(102)
                .setName("Noise-Cancelling Headphones")
                .setDescription("Over-ear Bluetooth headphones with 35-hour battery life")
                .setPrice(249.50)
                .setAvailable(true)
                .setCategory("Electronics")
                .setRating(4.7f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(103)
                .setName("4K USB-C Monitor")
                .setDescription("27-inch IPS display with 65W power delivery")
                .setPrice(379.00)
                .setAvailable(false)
                .setCategory("Electronics")
                .setRating(4.6f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(104)
                .setName("Designing Data-Intensive Applications")
                .setDescription("Comprehensive guide to distributed systems and storage engines")
                .setPrice(45.00)
                .setAvailable(true)
                .setCategory("Books")
                .setRating(4.9f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(105)
                .setName("Clean Architecture")
                .setDescription("Software structure and design principles by Robert C. Martin")
                .setPrice(38.50)
                .setAvailable(true)
                .setCategory("Books")
                .setRating(4.5f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(106)
                .setName("Smart LED Desk Lamp")
                .setDescription("Adjustable color temperature lamp with wireless charging base")
                .setPrice(54.99)
                .setAvailable(true)
                .setCategory("Home")
                .setRating(4.4f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(107)
                .setName("Ceramic Pour-Over Coffee Maker")
                .setDescription("600ml dripper and carafe set for manual brewing")
                .setPrice(32.00)
                .setAvailable(false)
                .setCategory("Home")
                .setRating(4.3f)
                .build());

        products.add(Product.newBuilder()
                .setProductId(108)
                .setName("Braided USB-C Thunderbolt Cable")
                .setDescription("2-meter 40Gbps data and 100W fast-charging cable")
                .setPrice(24.99)
                .setAvailable(true)
                .setCategory("Accessories")
                .setRating(4.7f)
                .build());
    }

    public Optional<com.example.product.Product> findById(int productId) {
        // TODO: Find and return a product by its ID.
        return products.stream()
                .filter(product -> product.getProductId() == productId)
                .findFirst();
    }

    public List<com.example.product.Product> findAll() {
        // TODO: Return all products.
        return Collections.unmodifiableList(products);
    }

    public List<com.example.product.Product> findAvailable() {
        // TODO: Return only products whose available field is true.
        return products.stream()
                .filter(Product::getAvailable)
                .collect(Collectors.toList());
    }
}