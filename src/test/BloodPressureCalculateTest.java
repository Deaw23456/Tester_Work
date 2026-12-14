package test;
import main.BloodPressureCalculate;
import org.junit.Test;
import static org.junit.Assert.*;

public class BloodPressureCalculateTest {

    @Test
    public void testHighBloodPressure() {
        BloodPressureCalculate calculator = new BloodPressureCalculate();
        assertEquals("HIGH", calculator.bloodPressureCategory(150, 100));
    }

    @Test
    public void testAtRiskBloodPressure() {
        BloodPressureCalculate calculator = new BloodPressureCalculate();
        assertEquals("AT_RISK", calculator.bloodPressureCategory(130, 85));
    }

    @Test
    public void testLowBloodPressure() {
        BloodPressureCalculate calculator = new BloodPressureCalculate();
        assertEquals("LOW", calculator.bloodPressureCategory(80, 50));
    }

    @Test
    public void testNormalBloodPressure() {
        BloodPressureCalculate calculator = new BloodPressureCalculate();
        assertEquals("NORMAL", calculator.bloodPressureCategory(110, 70));
    }

    @Test
    public void testInvalidSystolicBloodPressure() {
        BloodPressureCalculate calculator = new BloodPressureCalculate();
        assertEquals("INVALID", calculator.isInValidBloodPressure(260, 100));
    }

    @Test
    public void testInvalidDiastolicBloodPressure() {
        BloodPressureCalculate calculator = new BloodPressureCalculate();
        assertEquals("INVALID", calculator.isInValidBloodPressure(120, 30));
    }

}