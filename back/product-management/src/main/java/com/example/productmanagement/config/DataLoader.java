package com.example.productmanagement.config;

import com.example.productmanagement.entity.Product;
import com.example.productmanagement.entity.User;
import com.example.productmanagement.repository.ProductRepository;
import com.example.productmanagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Créer un utilisateur admin par défaut
        if (!userRepository.existsByEmail("admin@admin.com")) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setFirstname("Administrator");
            admin.setEmail("admin@admin.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            userRepository.save(admin);
            System.out.println("Admin user created: admin@admin.com / admin123");
        }

        // Créer un utilisateur test
        if (!userRepository.existsByEmail("user@test.com")) {
            User user = new User();
            user.setUsername("testuser");
            user.setFirstname("Test");
            user.setEmail("user@test.com");
            user.setPassword(passwordEncoder.encode("test123"));
            userRepository.save(user);
            System.out.println("Test user created: user@test.com / test123");
        }

        // Créer quelques produits d'exemple
        if (productRepository.count() == 0) {
            createSampleProducts();
            System.out.println("Sample products created");
        }
    }

    private void createSampleProducts() {
        Product product1 = new Product();
        product1.setCode("LAPTOP001");
        product1.setName("MacBook Pro 16\"");
        product1.setDescription("Ordinateur portable haute performance avec processeur M2 Pro");
        product1.setImage("macbook-pro-16.jpg");
        product1.setCategory("Informatique");
        product1.setPrice(2999.99);
        product1.setQuantity(15);
        product1.setInternalReference("REF-LAPTOP-001");
        product1.setShellId(1L);
        product1.setInventoryStatus(Product.InventoryStatus.INSTOCK);
        product1.setRating(4.8);
        productRepository.save(product1);

        Product product2 = new Product();
        product2.setCode("PHONE001");
        product2.setName("iPhone 15 Pro");
        product2.setDescription("Smartphone dernière génération avec caméra avancée");
        product2.setImage("iphone-15-pro.jpg");
        product2.setCategory("Téléphonie");
        product2.setPrice(1199.99);
        product2.setQuantity(5);
        product2.setInternalReference("REF-PHONE-001");
        product2.setShellId(2L);
        product2.setInventoryStatus(Product.InventoryStatus.LOWSTOCK);
        product2.setRating(4.6);
        productRepository.save(product2);

        Product product3 = new Product();
        product3.setCode("TABLET001");
        product3.setName("iPad Air");
        product3.setDescription("Tablette performante pour le travail et le divertissement");
        product3.setImage("ipad-air.jpg");
        product3.setCategory("Tablettes");
        product3.setPrice(599.99);
        product3.setQuantity(0);
        product3.setInternalReference("REF-TABLET-001");
        product3.setShellId(3L);
        product3.setInventoryStatus(Product.InventoryStatus.OUTOFSTOCK);
        product3.setRating(4.4);
        productRepository.save(product3);

        Product product4 = new Product();
        product4.setCode("WATCH001");
        product4.setName("Apple Watch Series 9");
        product4.setDescription("Montre connectée avec suivi de santé avancé");
        product4.setImage("apple-watch-9.jpg");
        product4.setCategory("Accessoires");
        product4.setPrice(429.99);
        product4.setQuantity(25);
        product4.setInternalReference("REF-WATCH-001");
        product4.setShellId(4L);
        product4.setInventoryStatus(Product.InventoryStatus.INSTOCK);
        product4.setRating(4.7);
        productRepository.save(product4);

        Product product5 = new Product();
        product5.setCode("HEADPHONE001");
        product5.setName("AirPods Pro 2");
        product5.setDescription("Écouteurs sans fil avec réduction de bruit active");
        product5.setImage("airpods-pro-2.jpg");
        product5.setCategory("Audio");
        product5.setPrice(279.99);
        product5.setQuantity(30);
        product5.setInternalReference("REF-AUDIO-001");
        product5.setShellId(5L);
        product5.setInventoryStatus(Product.InventoryStatus.INSTOCK);
        product5.setRating(4.5);
        productRepository.save(product5);
    }
}