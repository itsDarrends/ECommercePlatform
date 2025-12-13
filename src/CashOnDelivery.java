public class CashOnDelivery extends Payment{
    public String deliveryAddress;

    public CashOnDelivery(double amount, String currency, String status, String referenceId, String deliveryAddress) {
        super(amount, currency, status, referenceId);
        this.deliveryAddress = deliveryAddress;
    }

    @Override
    public void processPayment(){
        System.out.println("Cash will be collected at delivery address: " + deliveryAddress);
    }

    @Override
    public boolean validate() {
        return false;
    }

    @Override
    public String getReference() {
        return null;
    }

}
