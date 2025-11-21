public abstract class Payment implements Payable{

        double amount;
        public String currency;
        public String status;
        public String referenceID;

        //Constructor
        public Payment (double amount, String currency, String status){
            this.amount = amount;
            this.currency = currency;
            this.status =  status;
            this.referenceID = "TXN-" + (int)(Math.random() * 10000);

        }

        public abstract void processPayment();


        public void generateReceipt(){
            System.out.println("Receipt for " + this.amount + " is in " + this.currency);
        }

        public void markAsCompleted(){
            this.status = "COMPLETED";
        }

        @Override
        public String getReference(){
            return this.referenceID;
        }
}