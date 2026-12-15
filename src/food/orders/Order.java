package food.orders;

import food.restaurants.FoodItem;

public class Order {

    private String orderId;
    private FoodItem item;
    private String restaurantName;

    private Double deliveryRadius;

    private DeliveryStatus status;

    private StringBuffer statusHistory;

    public Order(String orderId, FoodItem item,
                 String restaurantName, Double deliveryRadius) {

        this.orderId = orderId;
        this.item = item;
        this.restaurantName = restaurantName;
        this.deliveryRadius = deliveryRadius;

        this.status = DeliveryStatus.ORDERED;

        this.statusHistory = new StringBuffer();

        statusHistory.append("ORDERED");
    }

    public String getOrderId() {
        return orderId;
    }

    public DeliveryStatus getStatus() {
        return status;
    }

    public Double getDeliveryRadius() {
        return deliveryRadius;
    }

    public void updateStatus(DeliveryStatus newStatus) {

        status = newStatus;

        synchronized (statusHistory) {

            statusHistory.append(" -> ");
            statusHistory.append(newStatus);
        }

        System.out.println(
            "\n[ORDER " + orderId + "] Status updated: " + newStatus
        );
    }

    public void displayReceipt() {

        System.out.println("\n==================================");
        System.out.println("          DELIVERY RECEIPT");
        System.out.println("==================================");

        System.out.println("Order ID       : " + orderId);
        System.out.println("Restaurant     : " + restaurantName);
        System.out.println("Food Item      : " + item.getName());
        System.out.println("Price          : Rs." + item.getPrice());
        System.out.println("Delivery Radius: " + deliveryRadius + " km");
        System.out.println("Final Status   : " + status);

        System.out.println("----------------------------------");

        synchronized (statusHistory) {
            System.out.println("Status History : " + statusHistory);
        }

        System.out.println("==================================");
    }
}