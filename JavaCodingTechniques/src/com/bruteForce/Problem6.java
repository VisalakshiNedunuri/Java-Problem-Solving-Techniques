package com.bruteForce;

//Problem 6: Count how many times a given number appears in an array.
//
//Input:
//arr = [2, 5, 2, 8, 2, 5, 9]
//target = 2
//
//Output:
//3
public class Problem6 {

	public static void main(String[] args) {
		int[] arr= {2,5,2,8,2,5,9};
		int n=arr.length;
		
		int target=2;
		
		int count=0;
		for(int i=0;i<n;i++) {
			if(arr[i]==target) {
				count++;
			}
		}
		System.out.println("count of "+target+" in the given array = "+count);

	}

}
