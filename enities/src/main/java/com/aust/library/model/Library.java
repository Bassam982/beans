package com.aust.library.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "cs_library")
public class Library
{
	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;

	@OneToMany(mappedBy = "lib", cascade = CascadeType.ALL)
	private List<Book> books;
}
