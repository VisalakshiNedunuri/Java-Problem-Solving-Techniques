package com.bruteForce;

//Problem 18: Count the Number of Contiguous Subarrays with an Even Sum
//
//Input:
//arr = {1, 2, 3}
//
//Output:
//Count = 2

public class Problem18 {

	public static void main(String[] args) {
		int[] arr = {1, 2, 3};
		int n=arr.length;
		
        int count=0;
		
		for(int i=0;i<n;i++) {
			int sum=0;
			for(int j=i;j<n;j++) {
				sum+=arr[j];
				
				if(sum%2==0) {
					count++;
				}
			}
		}
		System.out.println("Count="+count);

	}

}
