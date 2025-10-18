package fastfood.impl;

import fastfood.entity.Products;
import fastfood.repository.ProductsRepository;
import fastfood.request.ProductsRequest;
import fastfood.service.ProductsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class ProductsImpl implements ProductsService {

    @Autowired
    ProductsRepository productsRepository;

    /**
     * Create a new product, validate if it exists in the database.
     * with the name, otherwise save it as a new product
     * @param request
     * @return
     */
    @Override
    public Products create(ProductsRequest request) {
        Products products = new Products();
        products.setName(request.getName().toLowerCase());
        products.setStock(request.getStock());
        //Search product
        Optional<Products> nameExist =
                Optional.ofNullable(productsRepository.findProductsByName(request.getName().toLowerCase()));
        if (nameExist.isPresent()) {
            //throw new NotFoundProducts("Producto con el mismo nombre ya registrado");
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Producto con el mismo nombre ya registrado");
        }
        //Save the product
        productsRepository.save(products);
        return products;
    }

    /**
     * Updates the product name and stock by product id.
     * @param request
     * @return
     */
    @Override
    public Products update(ProductsRequest request) {
        Products products = new Products();
        if (productsRepository.findById(request.getId()).isPresent()) {
            products.setId(request.getId());
            products.setName(request.getName().toLowerCase());
            products.setStock(request.getStock());
            productsRepository.save(products);
        }else{
            //throw new NotFoundProducts(HttpStatus.BAD_REQUEST,"Producto no encontrado");
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Producto no encontrado");
        }
        return products;
    }

    /**
     * Displays all products in the database.
     * @return
     */
    @Override
    public List findProducts() {
        return productsRepository.findAll();
    }

    /**
     * Create a new product in the data base.
     * @param name
     * @return
     */
    @Override
    public Products findProductsByName(String name) {
        return productsRepository.findProductsByName(name);
    }

    /**
     * Disable product by id.
     * @param request
     * @return
     */
    @Override
    public Products disableProductsByid(ProductsRequest request) {
        Products products = new Products();
        if (productsRepository.findById(request.getId()).isPresent()) {
            products.setId(request.getId());
            products.setStock(productsRepository.findById(request.getId()).get().getStock());
            products.setName(productsRepository.findById(request.getId()).get().getName());
            products.setStatus(request.getStatus());
            productsRepository.save(products);
        }else{
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Producto no encontrado");
        }
        return products;
    }

    /**
     * The customer's order is placed, stock is verified.
     * @param request
     * @return
     */
    @Override
    public Products orderCustomer(ProductsRequest request) {
        Products products = new Products();
        if (productsRepository.findById(request.getId()).isPresent()) {
            products.setId(request.getId());
            products.setName(productsRepository.findById(request.getId()).get().getName());
            products.setStock(request.getStock());
            products.setStatus(productsRepository.findById(request.getId()).get().getStatus());
            if (request.getStock() > productsRepository.findById(request.getId()).get().getStock()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "No se puede surtir el producto " +
                                productsRepository.findById(request.getId()).get().getName() + " no existe stock");
            }
            products.setStock(productsRepository.findById(request.getId()).get().getStock()-request.getStock());
            productsRepository.save(products);
        }else{
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Producto no encontrado");
        }
        return products;
    }
}
