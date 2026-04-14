package com.example.billingsoftware.service;

import com.example.billingsoftware.io.ItemRequest;
import com.example.billingsoftware.io.ItemResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ItemService {
    ItemResponse add(ItemRequest request, MultipartFile file);
    List<ItemResponse> fetchItems();
    void deleteItems(String itemId);
}
