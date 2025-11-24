package ie.atu;

import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BankAccountTest {
    BankAccount account;

    @BeforeEach
    public void setUp()
    {
        account = new BankAccount();
    }

    void constructorInitialisation()
    {
        account = new BankAccount("ACC12345", "Beatrice", 100);
        assertEquals("ACC1234", account.getAccNo());
        assertEquals("Beatrice", account.getName());
        assertEquals(100, account.getBalance());
    }
}
