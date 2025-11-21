public class CardPayment extends Payment{

    String cardNumber;
    String cardHolderName;
    String expiryDate;

    public CardPayment (double amount, String currency, String status, String cardNumber, String cardHolderName, String expiryDate){
        super(amount, currency, status);
        this.cardHolderName = cardHolderName;
        this.cardNumber = cardNumber;
        this. expiryDate = expiryDate;
    }

    @Override
    public void processPayment(){
        System.out.println("Authorizing card payment for " + cardHolderName);
    }

    public void validateCard() {
        System.out.println("Validating card number format...");
    }

    @Override
    public boolean validate() {
        return cardNumber != null && !cardNumber.isEmpty()
                && cardHolderName != null && !cardHolderName.isEmpty()
                && expiryDate != null && !expiryDate.isEmpty();
    }

}
