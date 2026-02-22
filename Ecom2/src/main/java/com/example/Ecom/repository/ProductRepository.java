package com.example.Ecom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.Ecom.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

	List<Product> findByName(String name);

	List<Product> findByPrice(float price);

	List<Product> findByNameAndPrice(String name, float price);

	// JPQL
	@Query("SELECT p FROM Product p  WHERE p.name = :name")
	List<Product> findByNameJPQL(@Param("name") String name);

	// Native Query
	// @Query("SELECT * From e_Product p WHERE name = :name", nativeQuery=true)
	@NativeQuery(value = "SELECT * FROM e_product WHERE name= :name")
	List<Product> findByNameNative(@Param("name") String name);

}
