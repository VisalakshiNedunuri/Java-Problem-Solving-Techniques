package com.bruteForce;

//Problem 12: Find the Longest Contiguous Subarray with a Positive Sum
//
//Input:
//arr = {-2, 1, 2, -1, 3, -5, 4, 2}
//
//Output:
//Length = 7
public class Problem12 {

	public static void main(String[] args) {
		int[] arr= {-2, 1, 2, -1, 3, -5, 4, 2};
		int n=arr.length;
		
		
		int maxLength=0;
		int start=0;
		int end=0;
		
		for(int i=0;i<n;i++) {
			int sum=0;
			for(int j=i;j<n;j++) {
				sum+=arr[j];
				if(sum>0 && (j-i+1)>maxLength) {
					maxLength=j-i+1;
					start=i;
					end=j;
				}
			}
		}
		System.out.println("Max Length="+maxLength);
		
		System.out.print("Contiguous Subarray is [");
		for(int i=start;i<=end;i++) {
			System.out.print(arr[i]);
			
			if(i<end) {
				System.out.print(",");
			}
		}
		System.out.print("]");

	}

}
