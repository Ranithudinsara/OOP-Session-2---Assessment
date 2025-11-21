public class PaymentTest {
    public static void main(String[] args) {

        CashOnDelivery cod = new CashOnDelivery(100, "LKR", "COMPLETED", "123 Street");
        BankTransfer bt = new BankTransfer(200, "AUD", "PENDING", "HNB", "123456", "REF001");
        CreditCardPayment cc = new CreditCardPayment(300, "INR", "COMPLETED", "1234-5678", "Stefan De Silva", "12/26", 1000);
        DebitCardPayment dc = new DebitCardPayment(150, "USD", "PENDING", "8765-4321", "Yasiru Ruwantha", "11/25", 500);


        System.out.println("CashOnDelivery valid? " + cod.validate());
        System.out.println("BankTransfer valid? " + bt.validate());
        System.out.println("CreditCard valid? " + cc.validate());
        System.out.println("DebitCard valid? " + dc.validate());

        System.out.println("\n--- Processing Payments ---\n");


        cod.processPayment();
        bt.processPayment();
        cc.processPayment();
        dc.processPayment();

        System.out.println("\n--- Applying Discounts ---\n");


        cc.applyDiscount(10);
        dc.applyDiscount(5);

        System.out.println("CreditCard final amount: " + cc.finalAmount());
        System.out.println("DebitCard final amount: " + dc.finalAmount());

        System.out.println("\n--- Generating Receipts ---\n");


        cod.generateReceipt();
        bt.generateReceipt();
        cc.generateReceipt();
        dc.generateReceipt();

        System.out.println("\n--- Reference IDs ---\n");


        System.out.println("COD Reference: " + cod.getReference());
        System.out.println("Bank Reference: " + bt.getReference());
        System.out.println("CC Reference: " + cc.getReference());
        System.out.println("DC Reference: " + dc.getReference());
    }
}
