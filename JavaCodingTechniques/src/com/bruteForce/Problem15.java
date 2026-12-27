package com.bruteForce;

//Problem 15: Find the Minimum Product of Any Contiguous Subarray
//
//Input:
//arr = {2, 3, -2, 4}
//
//Output:
//Minimum Product = -12
public class Problem15 {

	public static void main(String[] args) {
		int[] arr= {2, 3, -2, 4};
		int n=arr.length;
		
		int minProduct=Integer.MAX_VALUE;
		
		for(int i=0;i<n;i++) {
			int product=1;
			for(int j=i;j<n;j++) {
				product*=arr[j];
				if(product<minProduct) {
					minProduct=product;
				}
			}
		}
		
		System.out.println("Minimum Product="+minProduct);

	}

}
