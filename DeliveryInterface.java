public interface DeliveryInterface {
    public int getDeliveryCharge();
    public void setDeliveryCharge(int deliveryCharge);
    public int getOrderId();
    public void setOrderId(int orderId) ;
    public void processOrder();
    public CustomerInterface getCustomer();
    public void setCustomer(CustomerInterface customer);

}
