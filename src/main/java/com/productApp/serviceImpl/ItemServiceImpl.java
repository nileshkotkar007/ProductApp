package com.productApp.serviceImpl;

import com.productApp.exception.ResourceNotFoundException;
import com.productApp.model.Item;
import com.productApp.model.Product;
import com.productApp.repository.ItemRepository;
import com.productApp.repository.ProductRepository;
import com.productApp.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ItemServiceImpl implements ItemService {

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private ProductRepository productRepository;

    @Override
    public Item addItemToProduct(Integer productId, Item item) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", productId));
        item.setProduct(product);
        return itemRepository.save(item);
    }

    @Override
    public Optional<Item> getItemById(Integer id) {
        return itemRepository.findById(id);
    }

    @Override
    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }

    @Override
    public Item updateItem(Integer id, Item updatedItem) {
        Item existing = itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item", "id", id));
        existing.setQuantity(updatedItem.getQuantity());
        return itemRepository.save(existing);
    }

    @Override
    public void deleteItem(Integer id) {
        if (!itemRepository.existsById(id)) {
            throw new ResourceNotFoundException("Item", "id", id);
        }
        itemRepository.deleteById(id);
    }
}
