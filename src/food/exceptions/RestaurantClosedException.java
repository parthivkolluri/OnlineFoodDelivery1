package food.exceptions;

public class RestaurantClosedException extends Exception {

    private static final long serialVersionUID = 1L;

    public RestaurantClosedException(String message) {

        super(message);
    }
}