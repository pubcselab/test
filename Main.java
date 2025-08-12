class Loan {
    protected double principal;
    protected double rate;  // annual interest rate in percentage
    protected int years;

    public Loan(double principal, double rate, int years) {
        this.principal = principal;
        this.rate = rate;
        this.years = years;
    }

    // Calculate simple interest
    public double calculateInterest() {
        return (principal * rate * years) / 100;
    }
}

class HomeLoan extends Loan {
    private double propertyValue;

    public HomeLoan(double principal, double rate, int years, double propertyValue) {
        super(principal, rate, years);
        this.propertyValue = propertyValue;
    }

    // Override - apply 10% discount on interest rate
    @Override
    public double calculateInterest() {
        double discountedRate = rate * 0.9;
        return (principal * discountedRate * years) / 100;
    }

    // Overload - calculate interest considering down payment
    public double calculateInterest(double downPayment) {
        double adjustedPrincipal = principal - downPayment;
        double discountedRate = rate * 0.9;
        return (adjustedPrincipal * discountedRate * years) / 100;
    }
}

class CarLoan extends Loan {
    private String carModel;

    public CarLoan(double principal, double rate, int years, String carModel) {
        super(principal, rate, years);
        this.carModel = carModel;
    }

    // Override - increase rate by 10%
    @Override
    public double calculateInterest() {
        double increasedRate = rate * 1.1;
        return (principal * increasedRate * years) / 100;
    }

    // Overload - calculate interest with rebate percentage
    public double calculateInterest(double rebatePercent) {
        double increasedRate = rate * 1.1;
        double interest = (principal * increasedRate * years) / 100;
        double rebateAmount = interest * rebatePercent / 100;
        return interest - rebateAmount;
    }
}

public class Main {
    public static void main(String[] args) {
        HomeLoan homeLoan = new HomeLoan(500000, 6, 15, 600000);
        System.out.println("Home Loan Interest (no down payment): " + homeLoan.calculateInterest());
        System.out.println("Home Loan Interest (with 50,000 down payment): " + homeLoan.calculateInterest(50000));

        CarLoan carLoan = new CarLoan(300000, 8, 5, "Sedan");
        System.out.println("Car Loan Interest (no rebate): " + carLoan.calculateInterest());
        System.out.println("Car Loan Interest (with 5% rebate): " + carLoan.calculateInterest(5));
    }
}
