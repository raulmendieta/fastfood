package fastfood.request;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductsRequest {

    /**
     * Represent the id products.
     */
    private Integer id;
    /**
     * Represent the name of products.
     */
    private String name;
    /**
     * Represent the stock available of products.
     */
    private Integer stock;
    /**
     * Is the status of products
     */
    private Short status;

}
