public interface CustomerInterface {
    public String getDeliveryType();
    public void setDeliveryType(String deliveryType);
    public String getItemName();
    public void setItemName(String itemName);
    public DeliveryInterface getEd() ;
    public void setEd(DeliveryInterface ed);
    public DeliveryInterface getSd();
    public void setSd(DeliveryInterface sd);

}
