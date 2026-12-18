package DSA_Topics;

import java.util.Arrays;

public class Bubble_sort {
   public static void main(String[] args) {
	   int arr[] = {5,1,4,2,3,6};
//	   int arr[] = {1,2,3,4,5,6};
	   boolean swapped ;
	   for(int i=0;i<arr.length-1;i++) {
		   swapped = false;
		   for(int j =0 ;j<arr.length-i-1;j++) {
			   if(arr[j]>arr[j+1]) {
				   int temp = arr[j];
				   arr[j] = arr[j+1];
				   arr[j+1] = temp;
				   swapped = true;
			   }
			   if(!swapped) {
				   break;	
			   }
		   } 
	   }
	   System.out.println(Arrays.toString(arr));
}
}
