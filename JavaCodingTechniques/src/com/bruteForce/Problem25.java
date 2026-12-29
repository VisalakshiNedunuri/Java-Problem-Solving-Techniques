package com.bruteForce;

//Problem 25: Find all pairs of elements whose difference equals a given target using brute force.
//
//Input:
//arr = {2, 7, 11, 15, 4, 9}
//target = 5
//
//Output:
//Pairs = (2, 7),  (4, 9)
public class Problem25 {

	public static void main(String[] args) {
		int[] arr = {2, 7, 11, 15, 4, 9};
		int n=arr.length;
		
		int target=5;
	
		for(int i=0;i<n;i++) {
			for(int j=i+1;j<n;j++) {
				if(Math.abs(arr[i]-arr[j])==target) {
					System.out.println("("+arr[i]+","+arr[j]+")");
				}
			}
		}
	}

}
