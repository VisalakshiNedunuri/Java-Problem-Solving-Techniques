package com.bruteForce;

//Problem 14: Find the Maximum Product of Any Contiguous Subarray
//
//Input:
//arr = {2, 3, -2, 4}
//
//Output:
//Product = 6
public class Problem14 {

	public static void main(String[] args) {
		int[] arr= {2,3,-2,4};
		int n=arr.length;
		
		int maxProduct=Integer.MIN_VALUE;
		for(int i=0;i<n;i++) {
			int product=1;
			for(int j=i;j<n;j++) {
				product*=arr[j];
				
				if(product>maxProduct) {
					maxProduct=product;
				}
				
				
			}
		}
		System.out.println("Maximum Product="+maxProduct);

	}

}
