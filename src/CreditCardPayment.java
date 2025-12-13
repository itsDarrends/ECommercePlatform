public class CreditCardPayment extends CardPayment implements Discount{
    private double creditLimit;
    public double discountedAmount  =-1;

    public CreditCardPayment(double amount, String currency, String status, String referenceId, String cardNumber, String cardHolderName, String expiryDate, double creditLimit){
        super(amount, currency, status, cardNumber, cardHolderName, expiryDate ,referenceId);
        this.creditLimit = creditLimit;
    }

    @Override
    public void processPayment(){
        System.out.println("Charging credit card with limit " + creditLimit + " for amount" + amount);
    }

    public void applyInterest(){
        System.out.println("Applying interest if payment is not settled by due date");
    }

    @Override
    public double applyDiscount(double percent) {
        discountedAmount = amount * (1 - percent/100.00);
        return discountedAmount;
    }

    @Override
    public double finalAmount() {
        return 0;
    }

    @Override
    public String getReference() {
        return null;
    }
}
