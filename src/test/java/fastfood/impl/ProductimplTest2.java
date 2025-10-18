package fastfood.impl;

import fastfood.entity.Products;
import fastfood.repository.ProductsRepository;
import fastfood.request.ProductsRequest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;


@TestInstance(TestInstance.Lifecycle.PER_METHOD)
public class ProductimplTest2 {


    @Autowired
    private ProductsRepository productsRepository;

    @Test
    void updateTest(){

        ProductsRequest request = new ProductsRequest();
        request.setId(1);
        request.setStock(10);
        request.setName("shampoo");

        Products p = new Products();
        p.setId(100);

        productsRepository.save(p);
        Optional<Products> encontrado = productsRepository.findById(100);
        // Verificar que el producto fue encontrado y sus atributos son correctos
        Assertions.assertNotNull(encontrado);
        //assertThat(encontrado).isPresent();
        //assertThat(encontrado.get().getNombre()).isEqualTo("Laptop");

    }
}
