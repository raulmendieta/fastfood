package fastfood.impl;

import fastfood.entity.Products;
import fastfood.repository.ProductsRepository;
import fastfood.request.ProductsRequest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.mockito.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@TestInstance(TestInstance.Lifecycle.PER_METHOD)
public class ProductsImplTest {

    @InjectMocks
    private ProductsImpl products;


    @Mock
    private ProductsRepository productsRepository;

    private Products product;

    @BeforeEach
    void setup(){
        MockitoAnnotations.initMocks(this);
        product= new Products();
        product.setStock(10);
        product.setStatus((short) 1);
        product.setName("shampoo1");
        product.setId(1);
    }

    /**
     *
     */
    @Test
    void createTest(){
        ProductsRequest request = new ProductsRequest();
        request.setId(2);
        request.setName("shampoo");
        request.setStock(10);
        request.setStatus((short) 1);
        Assertions.assertNotNull(products.create(request));
    }

    //Pendiente
    @Test
    void createTestException(){
        ProductsRequest request = new ProductsRequest();
        request.setStock(10);
        request.setName("shampoo");
        request.setId(100);

        productsRepository.save(product);
        Mockito.when(productsRepository
                .findProductsByName(Mockito.any()))
                .thenReturn(product);
        Assertions.assertThrows(ResponseStatusException.class,()->
                products.create(request));
    }

    @Test
    void updateTestException(){
        ProductsRequest request = new ProductsRequest();
        request.setId(1);
        request.setStock(10);
        request.setName("shampoo");
        Assertions.assertThrows(ResponseStatusException.class,()->products.update(request));
    }

    @Test
    void updateTest(){
        ProductsRequest request = new ProductsRequest();
        request.setId(1);
        request.setStock(10);
        request.setName("shampoo");

        productsRepository.save(product);
        Mockito.when(productsRepository.findById(Mockito.any()))
                .thenReturn(Optional.of(product));
        Assertions.assertNotNull(products.update(request));
    }

    @Test
    void findProductsTest(){
        List<Products> productsList = new ArrayList<>();
        Mockito.when(productsRepository.findAll()).thenReturn(productsList);
        Assertions.assertNotNull(products.findProducts());
    }

    @Test
    void findProductsByName(){
        Mockito.when(productsRepository
                .findProductsByName(Mockito.any())).thenReturn(product);
        Assertions.assertNotNull(products
                .findProductsByName(Mockito.any()));
    }

    @Test
    void disableProductsByidTestException()
    {
        ProductsRequest request = new ProductsRequest();
        request.setId(1);
        request.setStock(10);
        request.setName("shampoo");
        Assertions.assertThrows(ResponseStatusException.class,
                ()->products.disableProductsByid(request));
    }

    @Test
    void disableProductsByidTest()
    {
        ProductsRequest request = new ProductsRequest();
        request.setId(1);
        request.setStock(10);
        request.setName("shampoo");

        productsRepository.save(product);
        Mockito.when(productsRepository.findById(Mockito.any()))
                .thenReturn(Optional.of(product));
        Assertions.assertNotNull(products.disableProductsByid(request));
    }


    @Test
    void orderCustomerException(){
        ProductsRequest request = new ProductsRequest();
        request.setId(1);
        request.setStock(10);
        request.setName("shampoo");
        Assertions.assertThrows(ResponseStatusException.class,
                ()->products.orderCustomer(request));
    }

    @Test
    void orderCustomer(){
        ProductsRequest request = new ProductsRequest();
        request.setId(1);
        request.setStock(10);
        request.setName("shampoo");

        productsRepository.save(product);
        Mockito.when(productsRepository.findById(Mockito.any()))
                .thenReturn(Optional.of(product));
        Assertions.assertNotNull(products.orderCustomer(request));
    }

    @Test
    void orderCustomerStock(){
        ProductsRequest request = new ProductsRequest();
        request.setId(1);
        request.setStock(60);
        request.setName("shampoo");

        productsRepository.save(product);
        Mockito.when(productsRepository.findById(Mockito.any()))
                .thenReturn(Optional.of(product));
        Assertions.assertThrows(ResponseStatusException.class,
                ()->products.orderCustomer(request));
    }


}
