package food.exceptions;

public class DeliveryZoneOutOfRangeException extends Exception {

    private static final long serialVersionUID = 1L;

    public DeliveryZoneOutOfRangeException(String message) {

        super(message);
    }
}