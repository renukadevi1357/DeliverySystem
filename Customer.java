public class Customer implements CustomerInterface {
    private String itemName;
    private String deliveryType;
    private DeliveryInterface ed;
    private DeliveryInterface sd;


    public Customer(String itemName,String deliveryType){
        this.itemName=itemName;
        this.deliveryType=deliveryType;
    }
    public Customer(){

    }

    public String getDeliveryType() {
        return deliveryType;
    }

    public void setDeliveryType(String deliveryType) {
        this.deliveryType = deliveryType;
    }



    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public DeliveryInterface getEd() {
        return ed;
    }

    public void setEd(DeliveryInterface ed) {
        this.ed = ed;
    }

    public DeliveryInterface getSd() {
        return sd;
    }

    public void setSd(DeliveryInterface sd) {
        this.sd = sd;
    }
}
