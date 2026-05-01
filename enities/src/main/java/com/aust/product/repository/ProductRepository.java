package com.aust.product.repository;

import com.aust.product.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>
{
    Product findByNameAndPriceGreaterThan(String name, double price);

    @Query(value = "select p from product p where name = ?1  and price > ?2")
    Product getName(String name, double price);

    @Query(value="select * from cs_product p where name = ?1 and price > ?2 ",nativeQuery = true)
    Product getNames(String name, double price);

    //https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html
}
