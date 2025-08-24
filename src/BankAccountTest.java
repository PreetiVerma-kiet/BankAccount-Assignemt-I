import static org.junit.Assert.*;
import org.junit.Test;

public class BankAccountTest {

    @Test
    public void testDeposit() {
        BankAccount acc = new BankAccount(101, 1000);
        acc.deposit(500);
        assertEquals(1500.0, acc.getBalance(), 0.01);
    }

    @Test
    public void testWithdrawValid() {
        BankAccount acc = new BankAccount(102, 2000);
        acc.withdraw(1000);
        assertEquals(1000.0, acc.getBalance(), 0.01);
    }

    @Test
    public void testWithdrawInvalidBelowMin() {
        BankAccount acc = new BankAccount(103, 1000);
        acc.withdraw(600);  // would take balance to 400 < 500, should be denied
        assertEquals(1000.0, acc.getBalance(), 0.01);
    }

    @Test
    public void testBankNameShared() {
        BankAccount acc1 = new BankAccount(104, 2000);
        BankAccount acc2 = new BankAccount(105, 3000);
        assertEquals(acc1.getBankName(), acc2.getBankName());
    }
}
