package ma.tp;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class CalculatorTest {
    @Test public void addition() { assertEquals(5, new Calculator().add(2, 3)); }
    @Test public void subtraction() { assertEquals(3, new Calculator().subtract(5, 2)); }
}
