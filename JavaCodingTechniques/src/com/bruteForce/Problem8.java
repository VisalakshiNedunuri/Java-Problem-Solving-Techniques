package com.bruteForce;

//Problem 8: Find all pairs of elements whose sum equals a given target.
//
//Input:
//arr = [2, 4, 3, 5, 7, 8, 1]
//target = 9
//
//Output:
//(2, 7)
//(4, 5)
//(8, 1)
public class Problem8 {

	public static void main(String[] args) {
		int[] arr= {2, 4, 3, 5, 7, 8, 1};
		int n=arr.length;
		
		int target=9;
		
		for(int i=0;i<n;i++) {
			for(int j=i+1;j<n;j++) {
				if(arr[i]+arr[j]==target) {
					System.out.println("("+arr[i]+","+arr[j]+")");
				}
			}
		}

	}

}
