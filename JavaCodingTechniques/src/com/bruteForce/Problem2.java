package com.bruteForce;

//Problem 2: Find the smallest element in an array.
//Input:arr = [8, 3, 12, 5, 7]
//Output:3
public class Problem2 {

	public static void main(String[] args) {
		int[] arr= {8,3,12,5,7};
		int n=arr.length;
		
		int minElement=arr[0];
		
		for(int i=1;i<n;i++) {
			if(arr[i]<minElement) {
				minElement=arr[i];
			}
		}
		System.out.println("Smallest Element in the array is : "+minElement);
	}

}
