package com.bruteForce;

//Problem 16: Count the Number of Contiguous Subarrays with a Negative Sum
//
//Input:
//arr = {1, -2, 3, -4}
//
//Output:
//Count = 6
public class Problem16 {

	public static void main(String[] args) {
		int[] arr= {1, -2, 3, -4};
		int n=arr.length;
		
		int count=0;
		
		for(int i=0;i<n;i++) {
			int sum=0;
			for(int j=i;j<n;j++) {
				sum+=arr[j];
				
				if(sum<0) {
					count++;
				}
			}
			
		}
		System.out.println("Count="+count);
	}

}
