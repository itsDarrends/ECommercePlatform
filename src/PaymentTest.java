import java.util.ArrayList;
import java.util.List;

public class PaymentTest{
    public static void main(String[] args) {
        CashOnDelivery cashOnDelivery = new CashOnDelivery(2000, "LKR", "PENDING", "0011", "Borelasgamuwa, Colombov");
        BankTransfer bankTransfer = new BankTransfer(2000, "LKR", "COMPLETED", "122", "BOC", "004455", "99");
        CreditCardPayment creditCardPayment = new CreditCardPayment(100, "USD", "COMPLETED", "00998877", "Danny", "10/26", "5000", 10);
        DebitCardPayment debitCardPayment = new DebitCardPayment(3000, "LKR", "COMPLETED", "009988", "D Villas", "12/27", "12", 2640);

        cashOnDelivery.processPayment();
        bankTransfer.processPayment();
        creditCardPayment.processPayment();
        debitCardPayment.processPayment();

        System.out.println(cashOnDelivery.generateReceipt());
        System.out.println(bankTransfer.generateReceipt());
        System.out.println(creditCardPayment.generateReceipt());
        System.out.println(debitCardPayment.generateReceipt());

        List<Payment> payments = new ArrayList<>();
        payments.add(cashOnDelivery);
        payments.add(bankTransfer);
        payments.add(creditCardPayment);
        payments.add(debitCardPayment);


        for (Payment p : payments) {
            p.processPayment();
        }
    }
}
