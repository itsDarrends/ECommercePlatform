public class DebitCardPayment extends CardPayment implements Discount{
    private double availableBalance;
    private double discountedAmount;

    public DebitCardPayment(double amount, String currency, String status, String referenceId, String cardNumber, String cardHolderName, String expiryDate,double availableBalance){
        super(amount, currency, status, referenceId, cardNumber, cardHolderName, expiryDate);
        this.availableBalance = availableBalance;
    }

    @Override
    public void processPayment(){
        System.out.println("Debiting from account balance " + availableBalance + " for amount " + amount);
        markAsCompleted();
    }

    @Override
    public double applyDiscount(double percent) {
        discountedAmount = amount *(1-percent/100);
        return discountedAmount ;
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
