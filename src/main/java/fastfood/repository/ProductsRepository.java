package fastfood.repository;

import fastfood.entity.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductsRepository extends JpaRepository<Products,Integer> {

    /**
     * Obtain the products of database by name.
     * @return
     */
    @Query("Select V from Products V where V.name=:name")
    Products findProductsByName(@Param("name")String name);

}
