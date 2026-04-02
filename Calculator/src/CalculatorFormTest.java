import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;

public class CalculatorFormTest{
    static CalculatorForm calc=new CalculatorForm();
    @Test
    public void testAddSub(){
        try{
            calc.testClick("CLEAR");
            calc.testClick("1");calc.testClick("+");
            calc.testClick("2");calc.testClick("=");
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        double result = calc.getResult();
        assertEquals(3,result,0);
    }
    @Test
    public void testMultiply() {
        try {
            calc.testClick("CLEAR");
            calc.testClick("3");
            calc.testClick("*");
            calc.testClick("4");
            calc.testClick("=");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        double result = calc.getResult();
        assertEquals(12.0, result, 0.001);
    }
    @Test
    public void testDivision() {
        try {
            calc.testClick("CLEAR");
            calc.testClick("1");
            calc.testClick("0");
            calc.testClick("/");
            calc.testClick("2");
            calc.testClick("=");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        double result = calc.getResult();
        assertEquals(5.0, result, 0.001);
    }
    @Test
    public void testFloatingPoint() {
        try {
            calc.testClick("CLEAR");
            calc.testClick("1");
            calc.testClick(".");
            calc.testClick("5");
            calc.testClick("+");
            calc.testClick("2");
            calc.testClick(".");
            calc.testClick("5");
            calc.testClick("=");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        double result = calc.getResult();
        // 1.5 + 2.5 = 4.0
        assertEquals(4.0, result, 0.001);
    }
    public static void main(String[] args){
        calc.showWindow();
        Result result = JUnitCore.runClasses(CalculatorFormTest.class);
        for(Failure failure:result.getFailures()){
            System.out.println(failure.toString());
        }
        System.out.println(result.wasSuccessful());
    }
}