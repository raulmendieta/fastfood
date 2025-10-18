package fastfood.controller;

import fastfood.entity.Products;
import fastfood.impl.ProductsImpl;
import fastfood.request.ProductsRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("products/")
public class ProductsController {

    @Autowired
    ProductsImpl  productsImpl;

    /**
     * Shows the products endpoint 1.
     * @return
     */
    @GetMapping("products")
    ResponseEntity<List<Products>> findProducts() {
        List<Products> products = productsImpl.findProducts();
        return new ResponseEntity<List<Products>>(products, HttpStatus.OK);
    }

    /**
     * Create a new product endpoint 2.
     * @param request
     * @return
     */
    @PostMapping("create")
    ResponseEntity<Products> guardar(@Valid @RequestBody ProductsRequest request){
        Products products= productsImpl.create(request);
        return new ResponseEntity<Products>(products,HttpStatus.OK);
    }

    /**
     * Update products in the database endpoint 3.
     * @param request
     * @return
     */
    @PutMapping("update")
    ResponseEntity<Products> update(@Valid @RequestBody ProductsRequest request){
        Products products= productsImpl.update(request);
        return new ResponseEntity<Products>(products,HttpStatus.OK);
    }

    /**
     * Disable products in the database endpoint 4.
     * @param request
     * @return
     */
    @PatchMapping("disable")
    ResponseEntity<Products> disable(@Valid @RequestBody ProductsRequest request) {
        Products products = productsImpl.disableProductsByid(request);
        return new ResponseEntity<Products>(products, HttpStatus.OK);
    }

    /**
     * Order customer endpoint 5.
     * @param request
     * @return
     */
    @PostMapping("order")
    ResponseEntity<Products>order(@Valid @RequestBody ProductsRequest request){
        Products products= productsImpl.orderCustomer(request);
        return new ResponseEntity<Products>(products,HttpStatus.OK);
    }

    /**
     * Search for products by name.
     * @param name
     * @return
     */
    @GetMapping("buscar-name/{name}")
    ResponseEntity<Products> buscarByName(@PathVariable String name){
        Products products = productsImpl.findProductsByName(name);
        return new ResponseEntity<Products>(products, HttpStatus.OK);
    }

}
