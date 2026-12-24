package com.bruteForce;

//Problem 3: Count the number of even and odd elements in an array.
//Input:arr = [2, 7, 4, 9, 6, 3, 8]
//Output:
//Even numbers: 4
//Odd numbers: 3
public class Problem3 {

	public static void main(String[] args) {
		int[] arr= {2,7,4,9,6,3,8};
		int n=arr.length;
		
		int countEven=0;
		int countOdd=0;
		for(int i=0;i<n;i++) {
			if(arr[i]%2==0) {
				countEven++;
			}else {
				countOdd++;
			}
		}
		
		System.out.println("Even Numbers Count : "+countEven);
		System.out.println("Odd Numbers Count : "+countOdd);

	}

}
