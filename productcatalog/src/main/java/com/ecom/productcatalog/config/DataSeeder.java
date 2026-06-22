package com.ecom.productcatalog.config;

import com.ecom.productcatalog.model.Category;
import com.ecom.productcatalog.model.Product;
import com.ecom.productcatalog.repository.CategoryRepository;
import com.ecom.productcatalog.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class DataSeeder implements CommandLineRunner {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public DataSeeder(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // clear all existing data
        productRepository.deleteAll();
        categoryRepository.deleteAll();

        // create categories
        Category electronics=new Category();
        electronics.setName("Electronics");

        Category clothing=new Category();
        clothing.setName("Clothing");

        Category home=new Category();
        home.setName("Home and Kitchen");

        categoryRepository.saveAll(Arrays.asList(electronics,home,clothing));

        // create products
        Product phone=new Product();
        phone.setName("SmartPhone");
        phone.setDescription("Latest model smartphone");
        phone.setImageUrl("https://placehold.net/600x400.png");
        phone.setPrice(699.99);
        phone.setCategory(electronics);

        Product laptop=new Product();
        laptop.setName("Laptop");
        laptop.setDescription("Latest model Laptop");
        laptop.setImageUrl("https://placehold.net/600x400.png");
        laptop.setPrice(999.99);
        laptop.setCategory(electronics);

        Product jacket=new Product();
        jacket.setName("Winter Jacket");
        jacket.setDescription("Warm and cozy jacket");
        jacket.setImageUrl("https://placehold.net/600x400.png");
        jacket.setPrice(129.99);
        jacket.setCategory(clothing);

        Product blender=new Product();
        blender.setName("Blender");
        blender.setDescription("High speed blender");
        blender.setImageUrl("https://placehold.net/600x400.png");
        blender.setPrice(89.99);
        blender.setCategory(home);

        productRepository.saveAll(Arrays.asList(phone,laptop,blender,jacket));
    }
}
