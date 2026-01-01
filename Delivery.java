public abstract class Delivery implements DeliveryInterface{
    private int orderId;
    private int deliveryCharge;
    private CustomerInterface customer;

    public int getDeliveryCharge() {
        return deliveryCharge;
    }

    public void setDeliveryCharge(int deliveryCharge) {
        this.deliveryCharge = deliveryCharge;
    }


    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }
    public void processOrder(){
        System.out.println("Order Placed for:");
        System.out.println(this.customer.getItemName());
        System.out.println("CUSTOMER ");
        System.out.println("Delivery Charge");
        System.out.println(this.deliveryCharge);
        System.out.println("OrderId");
        System.out.println(this.orderId);
    }

    public CustomerInterface getCustomer() {
        return customer;
    }

    public void setCustomer(CustomerInterface customer) {
        this.customer = customer;
    }
}
