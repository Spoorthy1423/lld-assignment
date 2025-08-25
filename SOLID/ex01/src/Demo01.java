package shop;

public class Demo01 {
    public static void main(String[] args) {
        TaxCalculator taxCalculator = new TaxCalculator(0.18);
        Notifier notifier = new EmailNotifier();
        OrderRepository orderRepository = new OrderRepository();

        OrderService service = new OrderService(taxCalculator, notifier, orderRepository);
        service.checkout("a@shop.com", 100.0);
    }
}
