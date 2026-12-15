package food.restaurants;

public class Beverage extends FoodItem {

    private int volume;

    public Beverage(int itemId, String name, double price,
                    String cuisine, int volume) {

        super(itemId, name, price, cuisine);
        this.volume = volume;
    }

    @Override
    public void displayDetails() {

        System.out.println(
            itemId + " | " + name +
            " | Rs." + price +
            " | " + volume + "ml"
        );
    }
}