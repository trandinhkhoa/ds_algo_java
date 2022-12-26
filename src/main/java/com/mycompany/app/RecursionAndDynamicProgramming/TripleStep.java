package com.mycompany.app.RecursionAndDynamicProgramming;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TripleStep {
    private static int tripleStepHelper(int sum, List<Integer> stepsArray, Map<Integer, Integer> memo) {
        if (sum < 0) return 0;
        if (sum == 0) return 1;
        if (memo.containsKey(sum)) {
            return memo.get(sum);
        }
        Integer result = 0;
        for (Integer step : stepsArray) {
            int partialSum = tripleStepHelper(sum - step, stepsArray, memo);
            memo.put(sum - step, partialSum);
            result += partialSum;
        }
        return result;
    }


    public static int tripleStep(int sum, List<Integer> stepsArray) {
        Map<Integer, Integer> memo = new HashMap<>();
        return tripleStepHelper(sum, stepsArray, memo);
    }

}
