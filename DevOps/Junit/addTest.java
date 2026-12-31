package DevOps.Junit;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class addTest {
    add obj;

    @BeforeEach
    public void setUp() {
        obj = new add();
        System.out.println("Setup executed");
    }

    @Test
    public void test1foradd() {
        assertEquals(10010, obj.sum(10, 10000));
        assertEquals(10, obj.sum(-10, 20));
        assertEquals(-20, obj.sum(0, -20));
    }
    @Test
    public void testException() {

        assertThrows(ArithmeticException.class, () -> {
            Math.addExact(Integer.MAX_VALUE, 1);
        });
    }
    @Test
    public void testTrue() {

        add obj = new add();

        assertTrue(obj.sum(10, 20) == 30);
        assertTrue(obj.sum(5, 5) > 0);
    }

    @AfterEach
    public void tearDown() {
        obj = null;
        System.out.println("Cleanup executed");
    }
}
