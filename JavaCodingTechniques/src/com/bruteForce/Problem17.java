package com.bruteForce;

//Problem 17: Find the Longest Contiguous Subarray with an Even Sum
//
//Input:
//arr = {2, 4, 1, 3, 6, 8}
//
//Output:
//Length = 6
public class Problem17 {

	public static void main(String[] args) {
		int[] arr = {2, 4, 1, 3, 6, 8};
		int n=arr.length;
		
		int length=0;
		
		for(int i=0;i<n;i++) {
			int sum=0;
			for(int j=i;j<n;j++) {
				sum+=arr[j];
				
				if(sum%2==0 && (j-i+1)>length) {
					length=j-i+1;
				}
			}
		}
		System.out.println("Length="+length);

	}

}
