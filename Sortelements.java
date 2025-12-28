package week4day2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Sortelements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//declare array
    String arr[]= {"HCL", "Wipro", "Aspire Systems", "CTS"};
    //create list
    List<String>list1=new ArrayList<String>();
    for(String ss:arr) {
    	//add values to list
    	list1.add(ss);
    }
    //print given list
    System.out.println("given list:"+list1);
    //sort the list
    Collections.sort(list1);
    //print the sorted list
    System.out.println("sorted list:"+list1);
    //create the list
    List<String>list2=new ArrayList<String>();
    for(int i=list1.size()-1;i>=0;i--) {
    	//add values to list
    	list2.add(list1.get(i));
    }
    //print reversed list
    System.out.println("reversed list:"+list2);
	}

}
