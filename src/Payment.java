public abstract class Payment implements Payable {
    double amount;
    String currency;
    String status;

    String referenceId;

    public Payment(double amount, String currency, String status, String referenceId ){
            this.amount = amount;
            this.currency = currency;
            this.status = status;
            this.referenceId = referenceId;
        }

        //getters and setters
        public double getAmount(){
            return amount;
        }
        public void setAmount(double amount){
            this.amount = amount;
        }

        public String getcurrency(){
            return currency;
        }
        public void setcurrency(String currency){
            this.currency = currency;
        }
        public String getstatus(){
            return status;
        }
        public void setstatus(String status){
            this.status = status;
        }

        //methods

        @Override
        public abstract boolean validate();
        public abstract void processPayment();

        public String generateReceipt() {
            return "Receipt for " + getAmount() + " " + getcurrency() + " Reference " + referenceId;
        }

        public void markAsCompleted() {
            status = "Completed";
            System.out.println("Processing generic payment...");
        }
}

