package food.delivery;

public class DeliveryRider implements Trackable {

    private String riderName;
    private double latitude;
    private double longitude;

    public DeliveryRider(String riderName) {

        this.riderName = riderName;

        this.latitude = 12.9716;
        this.longitude = 77.5946;
    }

    @Override
    public void updateLocation() {

        latitude += 0.002;
        longitude += 0.003;
    }

    @Override
    public void displayLocation() {

        System.out.println(
            "[RIDER] " + riderName +
            " | Latitude: " + latitude +
            " | Longitude: " + longitude
        );
    }
}