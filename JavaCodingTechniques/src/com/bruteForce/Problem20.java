package com.bruteForce;

import java.util.Scanner;

//Problem 20: Find the Minimum Sum of a Contiguous Subarray of Length K
//
//Input:
//arr = {2, 1, 5, 1, 3, 2}
//k = 3
//
//Output:
//Minimum Sum = 6

public class Problem20 {

	public static void main(String[] args) {
		int[] arr = {2, 1, 5, 1, 3, 2};
		int n=arr.length;
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter k value= ");
		int k=sc.nextInt();
		
		int minSum=Integer.MAX_VALUE;
		for(int i=0;i<=n-k;i++) {
			int sum=0;
			for(int j=i;j<i+k;j++) {
	    		sum+=arr[j];
			}	
			if(sum<minSum) {
				minSum=sum;
			}
				
		}
		System.out.println("Minimum sum="+minSum);
		
		

	}

}
