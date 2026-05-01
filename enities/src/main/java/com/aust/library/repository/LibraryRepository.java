package com.aust.library.repository;

import com.aust.library.model.Book;
import com.aust.library.model.Library;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface LibraryRepository extends JpaRepository<Library, Long>
{
	Library findByName(String name);


	List<Library> findByBooks_titleContainsAndBooks_author(String title, String author);

	@Query(value = "select * from cs_library l join cs_books b on l.id = b.lib_id where b.book_title like %:title% and b.book_author = :author", nativeQuery = true)
	List<Library> getByTitleAndAuthor(String title, String author);

	@Query(value = "select l from Library l join l.books b where b.title like %:title% and b.author = :author", nativeQuery = false)
	List<Library> getByTitleAndAuthorAndnativeFalse(String title, String author);


	List<Library> findByBooksIn(List<Book> books);

	@Query(value = "select * from cs_library l where l.id in (select lib_id from cs_books where id in :books)", nativeQuery = true)
	List<Library> getAllLibrariesByBooksIn(List<Book> books);
}
