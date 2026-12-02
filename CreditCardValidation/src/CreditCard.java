public class CreditCard {
    public boolean getDigitLength(String digit) {
        if (digit.length() < 13 || digit.length() > 16) {
            return false;
        }
        return true;
    }

    public String getCardNumber(String cardNumber) {

        int sum = 0;
        for (int index = cardNumber.length() - 1; index >= 0; index -= 2) {
            int digit = Character.getNumericValue(cardNumber.charAt(index));
            int cardIndexNumber= digit * 2;


            if (cardIndexNumber > 9) {
                digit -= 9;
            }
            sum += cardIndexNumber;
            if (sum % 10 == 0) {
                return "Valid number";
            }

        }
        return "invalid number";
    }

    public  String getCardType(String cardType) {
        if (cardType.startsWith("4")) {
            return "Visa Card";
        } else if (cardType.startsWith("5")) {
            return "Master Card";
        } else if (cardType.startsWith("36")) {
            return "American Express Cards";
        } else if (cardType.startsWith("6")) {
            return "Discover card";
        } else {
            return "invalid card type";
        }
    }
}







