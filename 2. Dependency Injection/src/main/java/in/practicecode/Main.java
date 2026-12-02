package in.practicecode;

import in.practicecode.notification.EmailService;
import in.practicecode.notification.NotificationService;
import in.practicecode.notification.PopUpNotificationService;
import in.practicecode.notification.SmsService;

// Creating an order service,where we can place an order and when order is placed we send a notification
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        NotificationService smsNotification = new SmsService();
        NotificationService popNotification = new PopUpNotificationService();
//        NotificationService emailNotification = new EmailService();

        OrderService order = new OrderService(popNotification);
        order.placeOrder();

        // Here very Important Things to know
        // Earlier, OrderService was creating its own dependency(NotificationService).[violating the two solid principles]
        // Now, Main creates the dependency and injects it into OrderService.
        // That's Dependency Injection(Instead of creating dependencies inside a class, we provide those dependencies from outside)

        // There is a Problem
        // Suppose we have 1000 services, we can inject their dependencies through main
        // and all the services will get their dependencies, so they can call their methods
        // But injection a lot of dependencies through main, makes the main very bulky
        // so Spring core resolves this problem as it will manage the dependencies,it will inject the dependencies

    }
}