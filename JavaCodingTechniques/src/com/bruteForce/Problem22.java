package com.bruteForce;

//Problem 22: Find the element that appears most frequently in an array using brute force.
//
//Input:
//arr = {2, 3, 2, 4, 3, 2, 5}
//
//Output:
//Most frequent element = 2
//Frequency = 3
public class Problem22 {

	public static void main(String[] args) {
		int[] arr = {2, 3, 2, 4, 3, 2, 5};
		int n=arr.length;
		
		int maxCount=0;
		int maxfreqElement=0;
		for(int i=0;i<n;i++) {
			int count=0;
			for(int j=0;j<n;j++) {
				if(arr[i]==arr[j]) {
					count++;
				}
			}
			if(count>maxCount) {
				maxCount=count;
				maxfreqElement=arr[i];
			}
		}
		
		System.out.println("Most Frequent Element="+maxfreqElement);
		System.out.println("Frequency="+maxCount);
	}

}
