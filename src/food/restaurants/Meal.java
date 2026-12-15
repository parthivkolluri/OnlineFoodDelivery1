package food.restaurants;

public class Meal extends FoodItem {

    private boolean vegetarian;

    public Meal(int itemId, String name, double price,
                String cuisine, boolean vegetarian) {

        super(itemId, name, price, cuisine);
        this.vegetarian = vegetarian;
    }

    @Override
    public void displayDetails() {

        System.out.println(
            itemId + " | " + name +
            " | Rs." + price +
            " | " + cuisine +
            " | " + (vegetarian ? "Veg" : "Non-Veg")
        );
    }
}