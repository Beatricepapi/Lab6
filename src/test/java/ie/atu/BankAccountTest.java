package ie.atu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BankAccountTest {
    BankAccount account;

    @BeforeEach
    public void setUp()
    {
        account = new BankAccount();
    }

    @Test
    void constructorInitialisation()
    {
        account = new BankAccount("ACC12345", "Beatrice", 100);
        assertEquals("ACC1234", account.getAccNo());
        assertEquals("Beatrice", account.getName());
        assertEquals(100, account.getBalance());
    }
    @Test
    void constructorNegativeInitialisation()
    {
        account = new BankAccount("ACC12345", "Beatrice", 100);
        Exception ex = assertThrows(IllegalArgumentException.class, () -> new BankAccount("ACC12345", "Beatrice", 100));
        assertEquals("Balance must be greater than 0.", ex.getMessage());
    }

}
