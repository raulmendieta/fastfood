package fastfood.exceptions;

public class NotFoundProducts extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public NotFoundProducts() {
        super();
    }

    public NotFoundProducts(String message) {
        super(message);
    }

}
