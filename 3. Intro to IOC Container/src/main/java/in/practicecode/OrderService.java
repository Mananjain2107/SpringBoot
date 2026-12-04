package in.practicecode;

import org.springframework.stereotype.Component;

@Component // annotation in Spring that tells Spring that this class should be managed by the Spring IoC Container as a Bean
           // means now we want that OrderService objects to be managed by Spring IOC container
public class OrderService {

    // We have hardcoded the PaymentService object inside the OrderService
    // This breaks single responsibility principle(class should have only one responsibility)
    // In this case OrderService depends on the PaymentService
    // So this PaymentService should be given from outside

    // ---> private PaymentService paymentService = new PaymentService();

    private PaymentService paymentService;

    // Here we are providing OrderService, the object of PaymentService from outside(externally)
    // so that OrderService does not created its own dependency own its own
    public OrderService(PaymentService paymentService){
        this.paymentService=paymentService;
    }

    public void orderPlaced(){
        paymentService.pay();
        System.out.println("Order Placed");
    }
}
