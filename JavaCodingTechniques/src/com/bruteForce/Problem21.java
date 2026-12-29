package com.bruteForce;

////Problem 21: Find the third-largest distinct element in an array using brute force.
//
//Input:
//arr = {12, 35, 1, 10, 34, 1, 35}
//
//Output:
//Third largest element = 12
public class Problem21 {
    public static void main(String[] args) {

        int[] arr = {12, 35, 1, 10, 34, 1, 35};
        int n = arr.length;

        for (int i = 0; i < n; i++) {

            boolean duplicateCurrent = false;

            for (int k = 0; k < i; k++) {
                if (arr[k] == arr[i]) {
                    duplicateCurrent = true;
                    break;
                }
            }

            if (duplicateCurrent) {
                continue;
            }

            int count = 0;

            for (int j = 0; j < n; j++) {
                if (arr[j] > arr[i]) {

                    boolean duplicate = false;

                    for (int k = 0; k < j; k++) {
                        if (arr[k] == arr[j]) {
                            duplicate = true;
                            break;
                        }
                    }

                    if (!duplicate) {
                        count++;
                    }
                }
            }

            if (count == 2) {
                System.out.println("Third largest element = " + arr[i]);
                return;
            }
        }

        System.out.println("Third largest distinct element does not exist.");
    }
}
