package com.bruteForce;

//Problem 9: Find the second-largest distinct element in an array without sorting it.
//
//Input:
//arr = [12, 35, 1, 10, 34, 1]
//
//Output:
//34
public class Problem9 {

	public static void main(String[] args) {
		int[] arr = {12, 35, 1, 10, 34, 1};
		int n=arr.length;
		
		int max1=arr[0];
		
		for(int i=0;i<n;i++) {
			if(arr[i]>max1) {
				max1=arr[i];
			}
		}
		int temp=max1;
		int max2=Integer.MIN_VALUE;
		for(int i=0;i<n;i++) {
			if(arr[i] !=temp && arr[i]>max2) {
				max2=arr[i];
			}
		}
		
		System.out.println(max2);

	}

}
