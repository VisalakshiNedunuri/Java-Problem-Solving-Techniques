package com.bruteForce;

//Problem 11: Find the maximum sum of any contiguous subarray using the brute force approach.
//
//Input:
//arr = [-2, 1, -3, 4, -1, 2, 1, -5, 4]
//
//Output:
//6

public class Problem11 {

	public static void main(String[] args) {
		int[] arr= {-2, 1, -3, 4, -1, 2, 1, -5, 4};
		int n=arr.length;
		
		
		int maxSum=Integer.MIN_VALUE;
		int start=0;
		int end=0;
		for(int i=0;i<n;i++) {
			int sum=0;
			for(int j=i;j<n;j++) {
				sum+=arr[j];
				if(sum>maxSum) {
					maxSum=sum;
					start=i;
					end=j;
				}
			}
		}
		System.out.println("Maximum Sum: "+maxSum);
		
		
		System.out.print("Contiguous Subarray is [");
		for(int i=start;i<=end;i++) {
			System.out.print(arr[i]);
			
			if(i<end) {
				System.out.print(",");
			}
		}
		System.out.print("]");;

	}

}
