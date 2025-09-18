import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CalculatorTests {

    private Calculator calculator = new CalculatorImpl();

    @Test
    void demoAddTest(){
        assertEquals(2, calculator.add(1,1));
    }
    @Test
    void demoSubTest(){
        assertEquals(2, calculator.sub(3,1));
    }
    @Test
    void demoMultiplicationTest(){
        assertEquals(1, calculator.multiplication(1,1));
    }
    @Test
    void demoDivTest() throws Exception {
        assertEquals(1, calculator.div(1,1));
    }
    @Test
    void testIdDivThrowsDivideByZeroException(){
        //calculator.div(1,0);
        Exception e = assertThrows(Exception.class,()->calculator.div(1,0));
        assertEquals("argument 2 cant be zero",e.getMessage());
    }

}
