package com.sn.service;

import java.util.List; 

import com.sn.dto.CategoryDto;
import com.sn.dto.CategoryResponse;

public interface CategoryService {
	public Boolean saveCategory(CategoryDto categoryDto);
	public List<CategoryDto> getAllCategory();
	public List<CategoryResponse> getActiveCategory();
}
