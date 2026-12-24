package com.bruteForce;

//Problem 5: Calculate the sum of all elements in an array.
//
//Input:
//arr = [10, 20, 30, 40, 50]
//
//Output:
//150
public class Problem5 {

	public static void main(String[] args) {
		int[] arr= {10,20,30,40,50};
		int n=arr.length;
		int sum=0;
		for(int i=0;i<n;i++) {
			sum+=arr[i];
		}
		System.out.println("Sum="+sum);

	}

}
