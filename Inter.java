package week4day1;

import java.util.ArrayList;
import java.util.List;

public class Inter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//declaration of array1
     int[] arr1= {3, 2, 11, 4, 6, 7};
     //declaration of array2
     int arr2[]= {1, 2, 8, 4, 9, 7};
     //create list1
     List<Integer> l1=new ArrayList<Integer>();
     for(int num:arr1) {
     //add array1 values to list1
     l1.add(num);
     }
     //print list1
     System.out.println("list1:"+l1);
   //create list2
     List<Integer> l2=new ArrayList<Integer>();
     for(int num:arr2) {
    	//add array2 values to list2
    	 l2.add(num);
     }
     //print list2
     System.out.println("list2:"+l2);
     //create list3 to add result
     List<Integer> l3=new ArrayList<Integer>();
     //compare list1 and list2 values
     for(int i=0;i<l1.size();i++) {
    		 if(l1.contains(l2.get(i))) {
     l3.add(l2.get(i));
    		 }
     }
     //print intersection list
     System.out.println("intersection list:"+l3);
    	 
     }

	}


