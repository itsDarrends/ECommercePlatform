public class BankTransfer extends Payment{
    private String bankName;
    private String accountNumber;
    private String referenceCode;

    public BankTransfer(double amount, String currency, String status, String referenceId, String bankName, String accountNumber, String referenceCode){
        super(amount, currency, status, referenceId);
        this.bankName = bankName;
        this.accountNumber = accountNumber;
        this.referenceCode = referenceCode;
    }
    @Override
    public void processPayment(){
        System.out.println("Initiating bank transfer to " + bankName + " using account " + accountNumber + " with reference " + referenceCode);
        markAsCompleted();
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
