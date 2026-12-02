import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CreditCardTest {
    CreditCard creditCard;
@BeforeEach
    public void setUp() {
    creditCard = new CreditCard();
}
@Test
    public void testForTheLengthOfTheDigit() {
    String digit = "4388576018410707";
    boolean actual =creditCard.getDigitLength(digit);
    assertTrue( actual);
}
@Test
    public void testForSecondIndexFromTheRightAndAdd() {
    String digit = "4388576018410707";
    String actual = creditCard.getCardNumber(digit);
    String expected = "Valid number";
    assertEquals(expected,actual);
}
@Test
    public void testForVisaCardNumber() {
    String digit = "4388576018410707";
    String actual = creditCard.getCardType(digit);
    String expected = "Visa Card";
    assertEquals(expected,actual);
    }
@Test
    public void testForMasterCard() {
    String digit = "5438857601841070";
    String actual = creditCard.getCardType(digit);
    String expected = "Master Card";
    assertEquals(expected,actual);
    }
 @Test
    public void testForAmericanExpressCards(){
    String digit = "3638857601841070";
    String actual = creditCard.getCardType(digit);
    String expected = "American Express Cards";
 }
 @Test
    public void testForDicoverCards(){
    String digit = "63885760184107";
    String actual = creditCard.getCardType(digit);
    String expected = "Discover Cards";
    }
}