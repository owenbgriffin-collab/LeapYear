package bsu.edu.cs222;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class LeapYearCalculatorTest {
    @Test
    public void test2024isLeapYear(){
        LeapYearCalculatorTest test = new LeapYearCalculatorTest();
        boolean result = LeapYear.isleapyear(2024);
        Assertions.assertTrue(result);
    }
}
