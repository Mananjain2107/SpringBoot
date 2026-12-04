package in.practicecode;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Here we did dependency injection in our OrderService means the dependency of
        // OrderService which is PaymentService, is injected from the main method(from outside)
        PaymentService paymentService = new PaymentService();
        OrderService orderService = new OrderService(paymentService);
        orderService.orderPlaced();

        // But we want that this dependency injection should not be handled by us manually(through main method) as it will
        // make main method very bulky, else this dependency injection should be handled by "Spring Core"

        // Here comes the IOC Container in springCore/SpringFramework
        // An IoC (Inversion of Control) Container is a component of the Spring Framework that creates, manages, and provides
        // objects (beans) to our application instead of allowing us to create and manage those objects manually.
    }
}