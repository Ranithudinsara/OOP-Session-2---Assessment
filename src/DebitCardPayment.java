public class DebitCardPayment extends CardPayment implements Discount{

    double availableBalance;
    double discountedAmount;

    public DebitCardPayment(double amount, String currency, String status, String cardNumber, String cardHolderName, String expiryDate, double availableBalance){
        super(amount, currency, status, cardNumber, cardHolderName, expiryDate);
        this.availableBalance = availableBalance;
    }

    @Override
    public void processPayment (){
        System.out.println(this.amount + " has been debited from your account");
    }

    public void checkSufficientBalance(){
        System.out.println("Checking if balance covers amount");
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
