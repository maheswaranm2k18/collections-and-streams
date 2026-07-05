package recussion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SubSequenceG {

	//It will not go for there recussion call after we get one match we restrict here.

	static List<List<Integer>> output;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {1, 2, 2};
		ArrayList<Integer> list = new ArrayList<>();
		int n = arr.length;
		//		int target = 3;
		//		int sum =  0;
		System.out.println(n);
		printfun(0, arr, list);
		subsetsWithDup(arr);
		System.out.println();
		System.out.println(output);

	}

	private static void printfun(int index, int[] arr, ArrayList<Integer> list) {
		// TODO Auto-generated method stub

		System.out.print(list);
		for( int i = index;i < arr.length; i++ )
		{
			if( i != index && arr[i] == arr[i-1] ) //skip the duplicates, except for the first time
				continue;
			list.add( arr[i]); //include
			printfun(index+1,arr,list); //explore
			list.remove( list.size()-1);//backtrack, remove the element
		}
	}
	
    public static List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort( nums ); //To handle duplicate first we sort the array ( adjacent elements will be similar )
        output = new ArrayList();
        backTracking( 0, nums, new ArrayList() );
        return output;
    }
    
    public static void backTracking( int index, int[] nums, List<Integer> list )
    {
        output.add( new ArrayList(list) );
//        for( int i = index;i < nums.length; i++ )
//        {
//            if( i != index && nums[i] == nums[i-1] ) //skip the duplicates, except for the first time
//                continue;
//            list.add( nums[i]); //include
//            backTracking(i+1,nums,list); //explore
//            list.remove( list.size()-1);//backtrack, remove the element
//        }
        
        for( int i = index;i < nums.length; i++ )
		{
			if( i != index && nums[i] == nums[i-1] ) //skip the duplicates, except for the first time
				continue;
			list.add( nums[i]); //include
			backTracking(i+1,nums,list); //explore
			list.remove( list.size()-1);//backtrack, remove the element
		}
    }

}
