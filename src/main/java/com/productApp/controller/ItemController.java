package com.productApp.controller;

import com.productApp.model.Item;
import com.productApp.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class ItemController {

    @Autowired
    private ItemService itemService;

    // POST /api/v1/products/{productId}/items — Add item to a product
    @PostMapping("/products/{productId}/items")
    public ResponseEntity<Item> addItemToProduct(@PathVariable("productId") Integer productId,
            @RequestBody Item item) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(itemService.addItemToProduct(productId, item));
    }

    // GET /api/v1/items — Get all items
    @GetMapping("/items")
    public ResponseEntity<List<Item>> getAllItems() {
        return ResponseEntity.ok(itemService.getAllItems());
    }

    // GET /api/v1/items/{id} — Get item by ID
    @GetMapping("/items/{id}")
    public ResponseEntity<Item> getItemById(@PathVariable("id") Integer id) {
        return itemService.getItemById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // PUT /api/v1/items/{id} — Update item quantity
    @PutMapping("/items/{id}")
    public ResponseEntity<Item> updateItem(@PathVariable("id") Integer id,
            @RequestBody Item item) {
        return ResponseEntity.ok(itemService.updateItem(id, item));
    }

    // DELETE /api/v1/items/{id} — Delete item
    @DeleteMapping("/items/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable("id") Integer id) {
        itemService.deleteItem(id);
        return ResponseEntity.noContent().build();
    }
}
