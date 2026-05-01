package com.aust.library.model;

import jakarta.persistence.*;

@Entity
@Table(name = "cs_books")
public class Book
{
	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "book_title")
	private String title;

	@Column(name = "book_author")
	private String author;


	@ManyToOne
	@JoinColumn(name = "library_id")
	private Library lib;

	public String getTitle()
	{
		return title;
	}

	public void setTitle(String title)
	{
		this.title = title;
	}

	public String getAuthor()
	{
		return author;
	}

	public void setAuthor(String author)
	{
	}

}
