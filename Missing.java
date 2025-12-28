package week4day1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Missing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//declaration of array
     int arr[]= {1, 2, 3, 4, 10, 6, 8};
     //craete empty list
     List<Integer>list=new ArrayList<Integer>();
     for(int num:arr) {
    	 //add values to lists
    	 list.add(num);
     }
     //prints the list
     System.out.println("list:"+list);
     //sort the list
     Collections.sort(list);
     //print sorted list
     System.out.println("sorted list:"+list);
     for(int i=0;i<list.size()-1;i++) {
    	 if(list.get(i)+1!= list.get(i+1)) {
    		 for (int j = list.get(i) + 1; j < list.get(i + 1); j++) {
    			//prints missing values
    		 System.out.println(j);
    	 }
     }
	}
  }
}
