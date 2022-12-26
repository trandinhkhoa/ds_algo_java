package com.mycompany.app;


import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import com.mycompany.app.Sort.Sort;

public class AppTest
{
    private boolean checkArrayAscending(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i+1]) {
                return false;
            }
        }
        return true;
    }
    @Test
    public void shouldAnswerWithTrue()
    {
        int[] arr = {3, 1, 2, 5, 0};
        Sort.sort(arr);
        assertTrue(checkArrayAscending(arr));
    }
}
