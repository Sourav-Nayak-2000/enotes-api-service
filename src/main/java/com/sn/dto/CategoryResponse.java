package com.sn.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// If single data needed then what to do? for this CategoryResponse
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CategoryResponse {
	private Integer id;
	private String name;
	private String description;
	/*
	 * CategoryResponse field must be same as Category class
	 * */
}
