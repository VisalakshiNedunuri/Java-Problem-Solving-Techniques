package com.bruteForce;

//Problem 4: Search for a given number in an array using a loop. If the number exists, print its index; otherwise, print -1.
//
//Input:
//arr = [10, 25, 7, 40, 15]
//target = 40
//
//Output:
//3
public class Problem4 {

	public static void main(String[] args) {
		int[] arr= {10,25,7,40,15};
		int n=arr.length;
		
		int target=40;
		
		int index=-1;
		for(int i=0;i<n;i++) {
			if(arr[i]==target) {
				index=i;
				break;
			}
		}
		System.out.println(index);
	

	}

}
