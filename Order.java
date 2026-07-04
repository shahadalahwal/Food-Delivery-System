
package assignment2;
import java.util.ArrayList;
public class Order {
    
    private int orderId;
    private Customer customer;
    private Restaurant restaurant;
    private ArrayList <String> foodItems = new ArrayList <>();
    private double deliveryCost;
    private Deliverable deliverer;

    public Order(int orderId, Customer customer, Restaurant restaurant) {
        this.orderId = orderId;
        this.customer = customer;
        this.restaurant = restaurant;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

    public ArrayList<String> getFoodItems() {
        return foodItems;
    }

    public void setFoodItems(ArrayList<String> foodItems) {
        this.foodItems = foodItems;
    }

    public double getDeliveryCost() {
        return deliveryCost;
    }

    public void setDeliveryCost(double deliveryCost) {
        this.deliveryCost = deliveryCost;
    }

    public Deliverable getDeliverer() {
        return deliverer;
    }

    public void setDeliverer(Deliverable deliverer) {
        this.deliverer = deliverer;
    }
    
    public void addFoodItem(String item){
        foodItems.add(item);
    }
    
    
}
