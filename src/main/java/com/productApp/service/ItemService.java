package com.productApp.service;

import com.productApp.model.Item;

import java.util.List;
import java.util.Optional;

public interface ItemService {

    Item addItemToProduct(Integer productId, Item item);

    Optional<Item> getItemById(Integer id);

    List<Item> getAllItems();

    Item updateItem(Integer id, Item item);

    void deleteItem(Integer id);
}
