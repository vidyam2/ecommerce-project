package com.vidya.ecommerce.controller;

import com.vidya.ecommerce.model.Product;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

    private static List<Product> products = new ArrayList<>();

    static {
        products.add(new Product(1,"Wireless Headphones","Premium ANC headphones 30hr battery",89.99,"Electronics","🎧",45,4.8));
        products.add(new Product(2,"Mechanical Keyboard","RGB Cherry MX switches",129.99,"Electronics","⌨",30,4.7));
        products.add(new Product(3,"Leather Wallet","Slim RFID-blocking wallet",34.99,"Accessories","👜",100,4.5));
        products.add(new Product(4,"Water Bottle","Vacuum insulated 750ml",27.99,"Lifestyle","🧴",80,4.6));
        products.add(new Product(5,"Desk Lamp","LED lamp with USB-C port",44.99,"Home","💡",60,4.4));
        products.add(new Product(6,"Bluetooth Speaker","360 sound IPX7 waterproof",59.99,"Electronics","🔊",55,4.7));
    }

    @GetMapping
    public List<Product> getAll() { return products; }

    @GetMapping("/{id}")
    public Product getById(@PathVariable int id) {
        return products.stream()
                .filter(p -> p.getId() == id)
                .findFirst().orElse(null);
    }

    @GetMapping("/search")
    public List<Product> search(@RequestParam String q) {
        return products.stream()
                .filter(p -> p.getName().toLowerCase().contains(q.toLowerCase()))
                .collect(Collectors.toList());
    }
}