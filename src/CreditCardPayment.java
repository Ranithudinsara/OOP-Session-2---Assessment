public class CreditCardPayment extends CardPayment implements Discount{

    double creditLimit;
    double discountedAmount;

    //constructor
    public CreditCardPayment (double amount, String currency, String status, String cardNumber, String cardHolderName, String expiryDate, double creditLimit){
        super(amount, currency, status, cardNumber, cardHolderName, expiryDate);
        this.creditLimit = creditLimit;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing credit card payment for " + cardHolderName);
        this.markAsCompleted();
    }


    public void applyInterest(){
        System.out.println("Applying interest if payment is not settled by due date");
    }

    @Override
    public void applyDiscount(double percent) {
        discountedAmount = amount * (1 - percent / 100);
    }


    @Override
    public double finalAmount() {
        return discountedAmount;
    }
}
