package com.mycompany.app.Expected.RecursionAndDynamicProgramming;

import java.util.List;

public class TripleStepExpected {
    public static int tripleStepExpected(int sum, List<Integer> stepsArray) {
        if (sum < 0) return 0;
        if (sum == 0) return 1;
        int result = 0;
        for (int step : stepsArray) {
            int partialSum = tripleStepExpected(sum - step, stepsArray);
            result += partialSum;
        }
        return result;
    }

}
