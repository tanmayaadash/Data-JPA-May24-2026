package com.example.Data_JPA_May26.repository;


import com.example.Data_JPA_May26.entity.Product;
import com.example.Data_JPA_May26.projection.ProductView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product,Integer> {
    //Derived Query Data JPA
    // Naming Rule: findBy +property +condition
    //finByName: List<Product> findByName(String name);
    //findByPriceLessThan(Double price):  List<Product> findByPriceLessThan(Double price);
    // findFirstByPriceDesc(): Product findFirstByPriceDesc();

    //Naming Rule: findBy + Property + Condition
    List<Product> findByName(String name);

    List<Product> findByPriceLessThan(Double price);

    Product findFirstByOrderByPriceDesc();

    // JPQL vs Native SQL
    @Query("SELECT p FROM Product p WHERE p.category = :category")
    List<Product> findByCategoryJPQL(@Param("category") String category);

    //@Query(value = "SELECT * FROM products WHERE category = :category", nativeQuery = true)
    @NativeQuery("SELECT * FROM products WHERE category = :category")
    List<Product> findByCategoryNative(@Param("category") String category);

    //Projection
    List<ProductView> findByCategory(String category);
    // select name, price from products;

}
