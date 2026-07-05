package JavaTPointArrays;

import java.util.HashSet;
import java.util.Set;

public class Arrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		/* Program to copy all the elements of one array into another array. */

		//		//Initialize array   
		//        int [] arr1 = new int [] {1, 2, 3, 4, 5};   
		//        //Create another array arr2 with size of arr1  
		//        int arr2[] = new int[arr1.length];  
		//        //Copying all elements of one array into another  
		//        for (int i = 0; i < arr1.length; i++) {   
		//            arr2[i] = arr1[i];   
		//        }    
		//        //Displaying elements of array arr1   
		//        System.out.println("Elements of original array: ");  
		//        for (int i = 0; i < arr1.length; i++) {   
		//           System.out.print(arr1[i] + " ");  
		//        }   
		//        System.out.println();  
		//        //Displaying elements of array arr2   
		//        System.out.println("Elements of new array: ");  
		//        for (int i = 0; i < arr2.length; i++) {   
		//           System.out.print(arr2[i] + " ");  
		//        }

		/* Program to find the frequency of each element of an array. */

		//		 //Initialize array   
		//        int [] arr = new int [] {1, 2, 8, 3, 2, 2, 2, 5, 1};   
		//        //Array fr will store frequencies of element  
		//        int [] fr = new int [arr.length];  
		//        int visited = -1;  
		//        for(int i = 0; i < arr.length; i++){  
		//            int count = 1;  
		//            for(int j = i+1; j < arr.length; j++){  
		//                if(arr[i] == arr[j]){  
		//                    count++;  
		//                    //To avoid counting same element again  
		//                    fr[j] = visited;  
		//                }  
		//            }  
		//            if(fr[i] != visited)  
		//                fr[i] = count;  
		//        }  
		//        //Displays the frequency of each element present in array  
		//        System.out.println("---------------------");  
		//        System.out.println(" Element | Frequency");  
		//        System.out.println("---------------------");  
		//        for(int i = 0; i < fr.length; i++){  
		//            if(fr[i] != visited)  
		//                System.out.println("    " + arr[i] + "    |    " + fr[i]);  
		//        }  
		//        System.out.println("---------------------");  

		/* Program to left rotate the elements of an array. */

		//		 //Initialize array   
		//        int [] arr = new int [] {1, 2, 3, 4, 5};   
		//        //n determine the number of times an array should be rotated  
		//        int n = 3;  
		//        //Displays original array  
		//        System.out.println("Original array: ");  
		//        for (int i = 0; i < arr.length; i++) {   
		//            System.out.print(arr[i] + " ");   
		//        }    
		//        //Rotate the given array by n times toward left  
		//        for(int i = 0; i < n; i++){  
		//            int j, first;  
		//            //Stores the first element of the array  
		//            first = arr[0];  
		//          
		//            for(j = 0; j < arr.length-1; j++){  
		//                //Shift element of array by one  
		//                arr[j] = arr[j+1];  
		//            }  
		//            //First element of array will be added to the end  
		//            arr[j] = first;  
		//        }  
		//        System.out.println();  
		//        //Displays resulting array after rotation  
		//        System.out.println("Array after left rotation: ");  
		//        for(int i = 0; i< arr.length; i++){  
		//            System.out.print(arr[i] + " ");  
		//        }  


		System.out.println("Hello World");
		//Initialize array   
		int [] arr = new int [] {1, 2, 3, 4, 2, 7, 8, 2, 3}; 
		boolean flage = true;

		System.out.println("Duplicate elements in given array: ");  
		//Searches for duplicate element  
		for(int i = 0; i < arr.length; i++) {  
			for(int j = i + 1; j < arr.length; j++) {  
				if(arr[i] == arr[j])  
				{
						System.out.println(arr[j]);
				}
			} 
		}
		
		
		
		 int[] numArray = {2, 6, 7, 6, 2, 19, 6, 19};
		    Set<Integer> numSet = new HashSet<Integer>();
		    for(int num : numArray){
		      // If add returns false
		      if(numSet.contains(num)){
		        System.out.println("Duplicate element found " + num);
		      }
		    }
	}

}
