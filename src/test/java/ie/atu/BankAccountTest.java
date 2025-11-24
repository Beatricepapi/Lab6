package ie.atu;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BankAccountTest {

    @Test
    void constructorInitialisation() {
        BankAccount account = new BankAccount("ACC12345", "Beatrice", 100);
        assertEquals("ACC12345", account.getAccNo());
        assertEquals("Beatrice", account.getName());
        assertEquals(100, account.getBalance());
    }

    @Test
    void constructorNegativeInitialisation() {
        Exception ex = assertThrows(IllegalArgumentException.class,
                () -> new BankAccount("ACC12345", "Beatrice", 0));
        assertEquals("Balance must be greater than 0.", ex.getMessage());
    }
}
