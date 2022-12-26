package com.mycompany.app.Sort;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Sort {
    public static void sort(int[] arr) {
        for (int i = 0; i < arr.length-1; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }

    }

    public static void sort(List<Integer> arr) {
        for (int i = 0; i < arr.size()-1; i++) {
            for (int j = i+1; j < arr.size(); j++) {
                if (arr.get(i) > arr.get(j)) {
                    Collections.swap(arr, i, j);
                }
            }
        }

    }
}
