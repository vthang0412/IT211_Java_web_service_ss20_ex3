package com.bai_03.config;

import com.bai_03.entity.AppUser;
import com.bai_03.entity.OrderItem;
import com.bai_03.entity.Product;
import com.bai_03.entity.PurchaseOrder;
import com.bai_03.repository.AppUserRepository;
import com.bai_03.repository.ProductRepository;
import com.bai_03.repository.PurchaseOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {
    @Autowired
    private AppUserRepository userRepo;
    @Autowired private ProductRepository productRepo;
    @Autowired private PurchaseOrderRepository orderRepo;
    @Autowired private PasswordEncoder encoder;

    @Override
    public void run(String... args) {
        if (userRepo.count() == 0) {
            AppUser user = new AppUser();
            user.setUsername("student1");
            user.setPassword(encoder.encode("demo123"));
            userRepo.save(user);

            Product p1 = new Product(); p1.setName("Bàn phím cơ"); p1.setPrice(100.0);
            Product p2 = new Product(); p2.setName("Chuột Logitech"); p2.setPrice(50.0);
            Product p3 = new Product(); p3.setName("Màn hình Dell"); p3.setPrice(300.0);
            productRepo.saveAll(List.of(p1, p2, p3));

            PurchaseOrder o1 = new PurchaseOrder();
            o1.setUser(user); o1.setStatus("COMPLETED"); o1.setOrderDate(LocalDate.now());
            OrderItem i1 = new OrderItem(); i1.setOrder(o1); i1.setProduct(p1); i1.setQuantity(2); i1.setUnitPrice(100.0);
            OrderItem i2 = new OrderItem(); i2.setOrder(o1); i2.setProduct(p2); i2.setQuantity(1); i2.setUnitPrice(50.0);
            o1.setItems(List.of(i1, i2));
            orderRepo.save(o1);

            PurchaseOrder o2 = new PurchaseOrder();
            o2.setUser(user); o2.setStatus("COMPLETED"); o2.setOrderDate(LocalDate.now());
            OrderItem i3 = new OrderItem(); i3.setOrder(o2); i3.setProduct(p1); i3.setQuantity(1); i3.setUnitPrice(100.0);
            OrderItem i4 = new OrderItem(); i4.setOrder(o2); i4.setProduct(p3); i4.setQuantity(1); i4.setUnitPrice(300.0);
            o2.setItems(List.of(i3, i4));
            orderRepo.save(o2);

            PurchaseOrder o3 = new PurchaseOrder();
            o3.setUser(user); o3.setStatus("CANCELED"); o3.setOrderDate(LocalDate.now());
            OrderItem i5 = new OrderItem(); i5.setOrder(o3); i5.setProduct(p2); i5.setQuantity(5); i5.setUnitPrice(50.0);
            o3.setItems(List.of(i5));
            orderRepo.save(o3);

        }
    }
}