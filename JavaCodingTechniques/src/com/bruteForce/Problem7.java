package com.bruteForce;

//Problem 7: Print all possible pairs of elements in an array.
//
//Input:
//arr = [1, 2, 3, 4]
//
//Output:
//(1, 2)
//(1, 3)
//(1, 4)
//(2, 3)
//(2, 4)
//(3, 4)
public class Problem7 {

	public static void main(String[] args) {
		int[] arr= {1,2,3,4};
		int n=arr.length;
		
		for(int i=0;i<n;i++) {
			for(int j=i+1;j<n;j++){
				System.out.println("("+arr[i]+","+arr[j]+")");
			}
		}

	}

}
