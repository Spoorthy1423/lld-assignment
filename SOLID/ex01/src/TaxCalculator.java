package ex01;


public class TaxCalculator {
    private final double taxRate;

    public TaxCalculator(double taxRate) {
        this.taxRate = taxRate;
    }

    public double calculate(double subTotal){
        return subTotal + subTotal * taxRate;
    }
}