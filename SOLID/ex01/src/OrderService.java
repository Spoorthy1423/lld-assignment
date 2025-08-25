package shop;

public class OrderService {
    private final TaxCalculator taxCalculator;
    private final Notifier notifier;
    private final OrderRepository orderRepository;

    public OrderService(TaxCalculator taxCalculator, Notifier notifier, OrderRepository orderRepository) {
        this.taxCalculator = taxCalculator;
        this.notifier = notifier;
        this.orderRepository = orderRepository;
    }

    public void checkout(String customerEmail, double subtotal) {
        double total = taxCalculator.calculate(subtotal);
        notifier.send(customerEmail, "Thanks! Your total is " + total);
        orderRepository.save(total);
    }
}
