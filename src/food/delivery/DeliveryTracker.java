package food.delivery;

import food.orders.Order;
import food.orders.DeliveryStatus;

public class DeliveryTracker extends Thread {

    private Order order;
    private DeliveryRider rider;

    public DeliveryTracker(Order order, DeliveryRider rider) {

        this.order = order;
        this.rider = rider;
    }

    @Override
    public void run() {

        try {

            Thread.sleep(2000);

            order.updateStatus(DeliveryStatus.PREPARING);

            Thread.sleep(3000);

            order.updateStatus(DeliveryStatus.OUT_FOR_DELIVERY);

            for (int i = 0; i < 5; i++) {

                rider.updateLocation();

                rider.displayLocation();

                Thread.sleep(1500);
            }

            order.updateStatus(DeliveryStatus.DELIVERED);

            System.out.println("\nDelivery completed successfully!");

        }

        catch (InterruptedException e) {

            System.out.println("Delivery tracking interrupted.");

            Thread.currentThread().interrupt();
        }
    }
}