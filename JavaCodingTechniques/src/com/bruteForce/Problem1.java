package com.bruteForce;

//Problem 1: Find the largest element in an array.
//Input: arr = [8, 3, 12, 5, 7]
//Output:12
public class Problem1 {

	public static void main(String[] args) {
		int[] arr= {8,3,12,5,7};
		int n=arr.length;
		int maxElement=arr[0];
		
		for(int i=1;i<n;i++) {
			if(arr[i]>maxElement) {
				maxElement=arr[i];
			}
		}
		
		System.out.print("Largest Element in the array is : "+maxElement);

	}

}
