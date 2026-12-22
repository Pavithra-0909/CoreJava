
package corejava.dsa.exceptionhandling;

public class FoodDelivery {

    String restaurantName;
    double restaurantDeliveryDistance, customerDeliveryDistance;

    public FoodDelivery(String restaurantName, double restaurantDeliveryDistance) {
        this.restaurantName = restaurantName;
        this.restaurantDeliveryDistance = restaurantDeliveryDistance;
    }

    public double getCustomerdeliveryDistance() {
        return customerDeliveryDistance;
    }

    public void setCustomerdeliveryDistance(double customerDeliveryDistance) {
        this.customerDeliveryDistance = customerDeliveryDistance;
    }

    public void foodDelivery() {

        System.out.println("Restaurant Name: " + restaurantName);
        System.out.println("Customer Distance: " + getCustomerdeliveryDistance());
        System.out.println("Max Radius: " + restaurantDeliveryDistance);

        try {
            if (customerDeliveryDistance > restaurantDeliveryDistance) {
                throw new ServiceUnavailableException("Service Unavailable to your Location");
            } else {
                System.out.println("Delivery Successful");
            }
        } catch (ServiceUnavailableException e) {
            System.out.println("Delivery Failed!");
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {

        FoodDelivery fd = new FoodDelivery("Paradise", 10);

        fd.setCustomerdeliveryDistance(12);

        fd.foodDelivery();
    }
}
