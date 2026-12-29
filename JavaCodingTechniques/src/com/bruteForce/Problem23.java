package com.bruteForce;

//Problem 23: Find all elements that appear more than once in an array using brute force.
//
//Input:
//arr = {4, 2, 7, 2, 4, 9, 2, 7}
//
//Output:
//Duplicate elements = 4, 2, 7
public class Problem23 {

	public static void main(String[] args) {
		int[] arr = {4, 2, 7, 2, 4, 9, 2, 7};
		int n=arr.length;
		
		System.out.print("Duplicate elements= ");
		
		for(int i=0;i<n;i++) {
			boolean alreadyChecked = false;

            for (int k = 0; k < i; k++) {
                if (arr[i] == arr[k]) {
                    alreadyChecked = true;
                    break;
                }
            }

            if (alreadyChecked) {
                continue;
            }
			int count=0;
			for(int j=0;j<n;j++) {
				if(arr[i]==arr[j]) {
					count++;
				}
			}
			if(count>1) {
				System.out.print(arr[i]+" ");
			}
		}

	}

}
