package com.mycompany.app;


import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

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

    private <T extends Comparable<T>> boolean checkArrayAscending(List<T> arr) {
        for (int i = 0; i < arr.size() - 1; i++) {
            if (arr.get(i).compareTo(arr.get(i+1)) > 0) {
                return false;
            }
        }
        return true;
    }

    @Test
    public void sortPrimitiveArray()
    {
        int[] arr = {3, 1, 2, 5, 0};
        Sort.sort(arr);
        assertTrue(checkArrayAscending(arr));
    }

    @Test
    public void sortCollectionOfGeneric()
    {
        List<Integer> arr = new ArrayList<>();

        Random random = new Random();
        for (int i = 0; i < 10; i++) {
            arr.add(random.nextInt());
        }

        Sort.sort(arr);
        assertTrue(checkArrayAscending(arr));
    }
}
