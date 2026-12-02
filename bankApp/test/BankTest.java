import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BankTest {
    Bank bank;

    @BeforeEach
    void setUp() {
        bank = new bank();

    }

    @Test
    void testForDeposit() {
        double deposit = 1000;
        String accountNumber = "9040987647";
        double actual = bank.deposit(deposit,accountNumber);
        double expected = deposit;
        assertEquals(actual, expected);

    }

    @Test
    void testForWithdraw() {
        String accountNumber =  "9040987647";
        bank.setPin("2486");
        bank.deposit(10000,"9040987647");

        double actual = bank.withdraw(7000,accountNumber, "2486i ");
        assertEquals(3000, actual);
    }

    @Test
    void testForBalance() {

        bank.setPin("2486");
        bank.setBalance(20000);

        double actual = bank.checkBalance("2486");

        assertEquals(20000, actual);
    }
}