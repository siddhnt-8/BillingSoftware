package com.example.billingsoftware.repository;

import com.example.billingsoftware.entity.Items;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ItemRepository extends JpaRepository<Items, Long> {

    Optional<Items> findByItemId(String id);

    Integer countByCategory_Id(Long categoryId);
}