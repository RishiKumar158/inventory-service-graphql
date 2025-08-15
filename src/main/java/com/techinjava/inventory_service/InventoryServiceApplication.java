package com.techinjava.inventory_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class InventoryServiceApplication {

	// @Autowired
	// private ProductRepository productRepository;


	// @PostConstruct
	// public void initDB() {
	// 	List<Product> products = Stream.of(
	// 		new Product("Apple iPhone 15", "Electronics", 999.99f, 20),
	// 		new Product("Samsung Galaxy S23", "Electronics", 899.99f, 15),
	// 		new Product("Google Pixel 8", "Electronics", 799.99f, 10),
	// 		new Product("OnePlus 11", "Electronics", 749.99f, 25),
	// 		new Product("Sony WH-1000XM5 Headphones", "Electronics", 399.99f, 30),
	// 		new Product("The Pragmatic Programmer", "Books", 49.99f, 50),
	// 		new Product("Nike Air Max 270", "Footwear", 129.99f, 40),
	// 		new Product("Levi's 501 Original Jeans", "Clothing", 59.99f, 35),
	// 		new Product("Hamilton Beach Blender", "Home Appliances", 89.99f, 18),
	// 		new Product("LEGO Star Wars Millennium Falcon", "Toys", 159.99f, 12)
	// 	).collect(Collectors.toList());

	// 	productRepository.saveAll(products);
	// }

	public static void main(String[] args) {
		SpringApplication.run(InventoryServiceApplication.class, args);
	}

}
