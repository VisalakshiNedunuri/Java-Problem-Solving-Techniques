package com.bruteForce;

//Problem 13: Find the Number of Subarrays with a Positive Sum
//
//Input:
//arr = {-2, 1, 2, -1, 3}
//
//Output:
//Count = 11
public class Problem13 {

	public static void main(String[] args) {
		int[] arr= {-2, 1, 2, -1, 3};
		int n=arr.length;
		
		int count=0;
		
		for(int i=0;i<n;i++) {
			int sum=0;
			for(int j=i;j<n;j++) {
				sum+=arr[j];
				if(sum>0) {
					count++;
				}
			}
		}
		System.out.println("Count="+count);
	}

}
