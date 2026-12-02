import java.util.Scanner;
public class CreditCardMethod {
    public static void main(String[] args) {
        CreditCard creditCardMethod = new CreditCard();
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the card number: ");
        String cardNumber = input.nextLine();

        System.out.println(creditCardMethod.getDigitLength(cardNumber));
        System.out.println(creditCardMethod.getCardNumber(cardNumber));
        System.out.println(creditCardMethod.getCardType(cardNumber));

    }

}
