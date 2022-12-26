package com.mycompany.app;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.mycompany.app.Expected.RecursionAndDynamicProgramming.TripleStepExpected;
import com.mycompany.app.RecursionAndDynamicProgramming.TripleStep;

public class TripleStepTest {
    @Test
    public void tripleStepTest_basic_1() {
        List<Integer> stepsArray = List.of(1, 2, 3);
        Integer sum = 10;
        int actualResult = TripleStep.tripleStep(sum, stepsArray);

        int expectedResult = TripleStepExpected.tripleStepExpected(sum, stepsArray);
        assertEquals(expectedResult, actualResult);
    }
}
