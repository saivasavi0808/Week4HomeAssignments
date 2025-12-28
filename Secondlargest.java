package week4day1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Secondlargest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	//declaration of array
    int arr[]= {3, 2, 11, 4, 6, 7};
    //create list
    List<Integer> list=new ArrayList<Integer>();
    for(int num:arr) {
    	//add values to list
    	list.add(num);
    }
    //print list
    System.out.println("List:"+list);  
    //sort values of list
    Collections.sort(list);
    //print sorted list
    System.out.println("sorted List:"+list);
    //print size of list
    System.out.println("size of list:"+list.size());
    //to get second largest value
    int s2 = list.get(list.size() - 2);
    System.out.println("second largest:"+s2);
	}

}
