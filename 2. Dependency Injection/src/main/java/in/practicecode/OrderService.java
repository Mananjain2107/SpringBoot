package in.practicecode;

import in.practicecode.notification.EmailService;
import in.practicecode.notification.NotificationService;
import in.practicecode.notification.PopUpNotificationService;
import in.practicecode.notification.SmsService;

public class OrderService {

    // An object of EmailService is created here.
    // The sendNotification() method is called using this object.

    // OrderService is dependent on EmailService
    // because it needs EmailService to send an email notification.

    // EmailService acts as a dependency of OrderService.
    // ****** //EmailService notification = new EmailService(); // In this case tight coupling was happening

    // Here Interface reference pointing to a class object((Runtime Polymorphism))
    // NotificationService is the reference type.
    // notification is the reference variable.
    // It can refer to objects of classes that implement NotificationService

    // NotificationService notification = new SmsService();
    // NotificationService notification = new EmailService();
    // ***** // NotificationService notification = new PopUpNotificationService(); //  Here also there is tight Coupling,
    // Even though we are using an interface reference, we are still directly creating an object of the concrete class.

//    Because here two solid principle are failing
//    1. Single Responsibility - Every class should have only one responsibility but here this class is handling multi responsibility(creating NotificationService object and
//                               handling the placeOrder method)

//    2. Open–Closed Principle - A class should be open for extension but closed for modification
    // We violate OCP because whenever we want to change the notification type (Email, SMS, Popup),
    // we must modify the existing OrderService class to create a different concrete object


    // NotificationService notification = new PopUpNotificationService();
    // So lets make a constructor of orderService class and pass an object of notificationService
    // instead of creating an object of the PopUpNotificationService.

    // by doing this both the solid principles are resolved
    // the class now have only one responsibility
    // also we are not modifying the class(means no concrete class object is created inside the OrderService class)
    NotificationService notification;

    public OrderService(NotificationService notification){
        this.notification = notification;
    }
    public void placeOrder() {
        System.out.print("Order Placed and ");
        notification.sendNotification();
    }
}