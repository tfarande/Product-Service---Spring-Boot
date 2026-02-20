package com.example.demo.service.impl;


import com.example.demo.entity.Item;
import com.example.demo.repo.ItemRepository;
import com.example.demo.service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;

    @Override
    public List<Item> getItemsByProductId(Long productId) {
        return itemRepository.findByProductId(productId);
    }
}
