package com.example.billingsoftware.service.serviceimp;

import com.example.billingsoftware.entity.Category;
import com.example.billingsoftware.io.CategoryRequest;
import com.example.billingsoftware.io.CategoryResponse;
import com.example.billingsoftware.repository.CategoryRepository;
import com.example.billingsoftware.repository.ItemRepository;
import com.example.billingsoftware.service.CategoryService;
import com.example.billingsoftware.service.FileUploadService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryServiceImp implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final FileUploadService fileUploadService;

    private final ItemRepository itemRepository;

    @Override
    public CategoryResponse add(CategoryRequest request, MultipartFile file) {
        String imgUrl =  fileUploadService.uploadFile(file);
        Category newCategory = convertToEntity(request);
        newCategory.setImgUrl(imgUrl);
        Category save = categoryRepository.save(newCategory);
        return convertToResponse(save);
    }

    @Override
    public List<CategoryResponse> read() {
        return categoryRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(String categoryId) {
        Category category = categoryRepository.findByCategoryId(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + categoryId));
        fileUploadService.deleteFile(category.getImgUrl());
        categoryRepository.delete(category);
    }

    private CategoryResponse convertToResponse(Category save) {
        Integer itemsCount = itemRepository.countByCategory_Id(save.getId());
        return CategoryResponse.builder()
                .categoryId(save.getCategoryId())
                .name(save.getName())
                .description(save.getDescription())
                .bgColor(save.getBgColor())
                .imgUrl(save.getImgUrl())
                .createdAt(save.getCreatedAt())
                .updatedAt(save.getUpdatedAt())
                .items(itemsCount)
                .build();
    }

    private Category convertToEntity(CategoryRequest request) {
        return Category.builder()
                .categoryId(UUID.randomUUID().toString())
                .name(request.getName())
                .description(request.getDescription())
                .bgColor(request.getBgColor())
                .build();
    }
}
