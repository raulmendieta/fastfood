package fastfood.service;

import fastfood.entity.Products;
import fastfood.request.ProductsRequest;

import java.util.List;

public interface ProductsService {

    /**
     * Saves product data in the database.
     * @param productsRequest
     * @return
     */
    Products create(ProductsRequest productsRequest);

    /**
     * Updates the product name and stock by product id.
     * @param productsRequest
     * @return
     */
    Products update(ProductsRequest productsRequest);

    /**
     * Obtain the products of database.
     * @return
     */
    List findProducts();

    Products findProductsByName(String name);

    /**
     * Disable product by id.
     * @param productsRequest
     * @return
     */
    Products disableProductsByid(ProductsRequest productsRequest);

    /**
     * Customer request for your order
     * @param productsRequest
     * @return
     */
    Products orderCustomer(ProductsRequest productsRequest);


}
