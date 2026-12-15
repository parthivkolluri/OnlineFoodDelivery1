import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import food.restaurants.*;
import food.orders.*;
import food.delivery.*;
import food.exceptions.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static List<Restaurant> restaurants = new ArrayList<>();

    static int orderCounter = 1001;

    public static void main(String[] args) {

        initializeRestaurants();

        while (true) {

            System.out.println("\n==================================");
            System.out.println("       FOOD DELIVERY SYSTEM");
            System.out.println("==================================");

            System.out.println("1. View Restaurants");
            System.out.println("2. View Restaurant Menu");
            System.out.println("3. Search Food Items");
            System.out.println("4. Place Order");
            System.out.println("5. Exit");

            System.out.print("\nEnter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    viewRestaurants();
                    break;

                case 2:
                    viewMenu();
                    break;

                case 3:
                    searchFood();
                    break;

                case 4:
                    placeOrder();
                    break;

                case 5:
                    System.out.println("Thank you for using our service!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Initialize sample restaurants
    static void initializeRestaurants() {

        Restaurant r1 = new Restaurant("Pizza Palace", true);

        r1.addFoodItem(
            new Meal(101, "Margherita Pizza", 199, "Italian", true)
        );

        r1.addFoodItem(
            new Meal(102, "Farmhouse Pizza", 299, "Italian", true)
        );

        r1.addFoodItem(
            new Meal(103, "Chicken Pizza", 349, "Italian", false)
        );

        r1.addFoodItem(
            new Beverage(104, "Cold Coffee", 99, "Beverage", 300)
        );

        Restaurant r2 = new Restaurant("Spice Kitchen", true);

        r2.addFoodItem(
            new Meal(201, "Paneer Butter Masala", 249, "Indian", true)
        );

        r2.addFoodItem(
            new Meal(202, "Chicken Biryani", 299, "Indian", false)
        );

        r2.addFoodItem(
            new Beverage(203, "Lassi", 79, "Beverage", 250)
        );

        Restaurant r3 = new Restaurant("Burger House", false);

        r3.addFoodItem(
            new Meal(301, "Veg Burger", 149, "American", true)
        );

        r3.addFoodItem(
            new Meal(302, "Chicken Burger", 199, "American", false)
        );

        restaurants.add(r1);
        restaurants.add(r2);
        restaurants.add(r3);
    }

    // Display restaurants
    static void viewRestaurants() {

        System.out.println("\n--------- RESTAURANTS ---------");

        for (int i = 0; i < restaurants.size(); i++) {

            Restaurant r = restaurants.get(i);

            System.out.println(
                (i + 1) + ". " + r.getName() +
                " [" + (r.isOpen() ? "OPEN" : "CLOSED") + "]"
            );
        }
    }

    // Select restaurant
    static Restaurant selectRestaurant() {

        viewRestaurants();

        System.out.print("\nSelect restaurant number: ");

        int choice = sc.nextInt();

        if (choice < 1 || choice > restaurants.size()) {

            System.out.println("Invalid restaurant selection.");

            return null;
        }

        return restaurants.get(choice - 1);
    }

    // Display menu
    static void viewMenu() {

        Restaurant restaurant = selectRestaurant();

        if (restaurant != null) {
            restaurant.displayMenu();
        }
    }

    // Search food items
    static void searchFood() {

        Restaurant restaurant = selectRestaurant();

        if (restaurant == null) {
            return;
        }

        System.out.println("\n1. Search by price range");
        System.out.println("2. Search by cuisine");

        System.out.print("Enter choice: ");

        int choice = sc.nextInt();

        if (choice == 1) {

            System.out.print("Minimum price: ");
            double min = sc.nextDouble();

            System.out.print("Maximum price: ");
            double max = sc.nextDouble();

            restaurant.searchMenu(min, max);
        }

        else if (choice == 2) {

            System.out.print("Enter cuisine: ");

            String cuisine = sc.next();

            restaurant.searchMenu(cuisine);
        }

        else {

            System.out.println("Invalid search choice.");
        }
    }

    // Place order
    static void placeOrder() {

        Restaurant restaurant = selectRestaurant();

        if (restaurant == null) {
            return;
        }

        try {

            if (!restaurant.isOpen()) {

                throw new RestaurantClosedException(
                    restaurant.getName() + " is currently closed!"
                );
            }

            restaurant.displayMenu();

            System.out.print("\nEnter Food Item ID: ");

            int itemId = sc.nextInt();

            FoodItem item = restaurant.getItem(itemId);

            if (item == null) {

                System.out.println("Food item not found!");

                return;
            }

            System.out.print("Enter delivery distance (km): ");

            Double distance = sc.nextDouble();

            if (distance <= 0 || distance > 10) {

                throw new DeliveryZoneOutOfRangeException(
                    "Delivery is available only within 10 km."
                );
            }

            String orderId = "ORD" + orderCounter++;

            Order order = new Order(
                orderId,
                item,
                restaurant.getName(),
                distance
            );

            System.out.println("\nOrder placed successfully!");

            System.out.println("Order ID: " + orderId);

            System.out.println("Status: " + order.getStatus());

            DeliveryRider rider = new DeliveryRider("Rider_01");

            DeliveryTracker tracker = new DeliveryTracker(order, rider);

            System.out.println("\nStarting delivery tracking...");

            tracker.start();

            System.out.println(
                "\nDelivery tracking is running in a separate thread."
            );

            tracker.join();

            order.displayReceipt();

        }

        catch (RestaurantClosedException |
               DeliveryZoneOutOfRangeException e) {

            System.out.println("\nORDER FAILED: " + e.getMessage());
        }

        catch (InterruptedException e) {

            System.out.println("Main thread interrupted.");

            Thread.currentThread().interrupt();
        }
    }
}