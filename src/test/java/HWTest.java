import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HWTest {

    @Test
    void greetingIsNotEmpty() {
        assertNotNull(HW.greeting());
        assertFalse(HW.greeting().isEmpty());
    }

    @Test
    void greetingContainsHello() {
        assertTrue(HW.greeting().contains("Hello"));
    }
}