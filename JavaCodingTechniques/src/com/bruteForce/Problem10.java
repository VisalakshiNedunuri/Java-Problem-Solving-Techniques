package com.bruteForce;

//Problem 10: Check whether an array contains duplicate elements.
//
//Input:
//arr = [4, 7, 2, 9, 7, 5]
//
//Output:
//Duplicate elements exist
public class Problem10 {

	public static void main(String[] args) {
		int[] arr = {4, 7, 2, 9, 7, 5};
		int n=arr.length;
		
		boolean status=false;
		for(int i=0;i<n;i++) {
			for(int j=i+1;j<n;j++) {
				if(arr[i]==arr[j]) {
					status=true;
					break;
				}
			}
		}
		if(status) {
			System.out.println("Duplicate Elements Exist");
		}

	}

}
