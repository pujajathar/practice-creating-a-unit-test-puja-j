package org.       example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AgeCalculatorTest {   //Test class mirrors the name of the class being tested
    @Test     //This test for happy path
    public void testAgeCalculatorWithAge25(){ //test method name clearly describes what is being tested
        AgeCalculator ageCalculator = new AgeCalculator();  //test runs independently
        int expected = 75;
        int result = ageCalculator.calculateAge(25);
        assertEquals(expected, result); //test uses appropriate assertions
    }

    @Test  //This test is for Edge case
    public  void testAgeCalculatorWithAge100() {
        AgeCalculator ageCalculator = new AgeCalculator();
        int expected = 0;
        int result = ageCalculator.calculateAge(100);
        assertEquals(expected, result);
    }


}
