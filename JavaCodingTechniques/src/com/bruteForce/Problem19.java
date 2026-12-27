package com.bruteForce;

import java.util.Scanner;

//Problem 19: Find the Maximum Sum of a Contiguous Subarray of Length K
//
//Input:
//arr = {2, 1, 5, 1, 3, 2}
//k = 3
//
//Output:
//Maximum Sum = 9

public class Problem19 {

	public static void main(String[] args) {
		int[] arr = {2, 1, 5, 1, 3, 2};
		int n=arr.length;
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter k value= ");
		int k=sc.nextInt();
		int maxSum=Integer.MIN_VALUE;
		for(int i=0;i<=n-k;i++) {
			int sum=0;
			for(int j=i;j<i+k;j++) {
				sum+=arr[j];
				
				if(sum>maxSum) {
					maxSum=sum;
				}
			}
		}
		System.out.println("Maximum sum="+maxSum);
		

	}

}
