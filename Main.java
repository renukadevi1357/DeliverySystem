import java.util.Scanner;

public class Main{
    public static void main(){
        CustomerInterface customer1=new Customer();

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter item name for customer1");
        String itemname=sc.nextLine();
        System.out.println("Enter delivery type for customer1");
        String deliverytype=sc.nextLine();

        customer1.setItemName(itemname);
        customer1.setDeliveryType(deliverytype);

        CustomerInterface customer2=new Customer();
        System.out.println("Enter item name for customer2");
        String itemname1=sc.nextLine();
        System.out.println("Enter delivery type for customer2");
        String deliverytype1=sc.nextLine();

        customer2.setItemName(itemname1);
        customer2.setDeliveryType(deliverytype1);

        if(customer1.getDeliveryType().equals("Standard")){
            DeliveryInterface sd=new StandardDelivery (1234,50);
            sd.setCustomer(customer1);
            customer1.setSd(sd);
            sd.processOrder();
        }
        else{
            DeliveryInterface ed=new ExpressDelivery (346,150);
            ed.setCustomer(customer2);
            customer1.setEd(ed);
            ed.processOrder();
        }
        if(customer2.getDeliveryType().equals("Standard")){
            DeliveryInterface sd=new StandardDelivery (1234,50);
            sd.setCustomer(customer1);
            customer2.setSd(sd);
            sd.processOrder();
        }
        else{
            DeliveryInterface ed=new ExpressDelivery (456,150);
            ed.setCustomer(customer2);
            customer2.setEd(ed);
            ed.processOrder();
        }


    }
}