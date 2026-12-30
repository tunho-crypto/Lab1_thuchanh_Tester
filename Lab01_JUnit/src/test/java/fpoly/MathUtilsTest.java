package fpoly;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

public class MathUtilsTest{
    private final MathUtils m = new MathUtils();
    
    @ParameterizedTest(name = "{0} la so nguyen to")
    @ValueSource(ints = {2, 3, 5, 13, 97})
    public void testIsPrimeTrue(int n){
        assertTrue(m.isPrime(n));
    }
    
    @ParameterizedTest(name = "max({0}, {1}, {2}) = {3}")
    @CsvSource({
        "1, 2, 3, 3",
        "9, 2, 3, 9",
        "1, 8, 3, 8",
        "-1, -2, -3, -1",
        "5, 5, 5, 5"
    })
    public void testMax(int a, int b, int c, int expected){
        assertEquals(expected, m.max(a, b, c));
    }
}