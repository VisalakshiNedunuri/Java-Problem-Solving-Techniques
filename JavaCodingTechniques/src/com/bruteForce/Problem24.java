package com.bruteForce;
//Problem 24: Find all elements that appear exactly once in an array using brute force.
//
//Input:
//arr = {4, 2, 7, 2, 9, 4, 5, 8}
//
//Output:
//Unique elements = 7 9 5 8
public class Problem24 {

	public static void main(String[] args) {
		int[] arr = {4, 2, 7, 2, 9, 4, 5, 8};
		int n=arr.length;
		
		System.out.print("Unique elements= ");
		for(int i=0;i<n;i++) {
			boolean alreadyChecked=false;
			for(int k=0;k<i;k++) {
				if(arr[k]==arr[i]) {
					alreadyChecked=true;
					break;
				}
			}
			if(alreadyChecked) {
				continue;
			}
			
			int count=0;
			for(int j=0;j<n;j++) {
				if(arr[i]==arr[j]) {
					count++;
				}
			}
			if(count==1) {
				System.out.print(arr[i]+" ");
			}
		}

	}

}
