public abstract class CardPayment extends Payment {
    private String cardNumber;
    private String cardHolderName;
    private String expiryDate;

    public CardPayment(double amount, String currency, String status, String referenceId, String cardNumber, String cardHolderName, String expiryDate) {
        super(amount, currency, status, referenceId);
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
        this.expiryDate = expiryDate;

    }

    @Override
    public void processPayment() {
        System.out.println("Authorizing card payment for " + cardHolderName + " ...");
    }

    private void validateCard() {
        System.out.println("Validating card number format...");
    }


    @Override
    public boolean validate() {
        if (cardNumber == null || cardNumber.isEmpty()) {
            return false;
        }

        if (expiryDate == null || expiryDate.isEmpty()) {
            return false;
        }

        if (cardHolderName == null || cardHolderName.isEmpty()) {
            return false;
        }

        return false;
    }



}
