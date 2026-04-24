package c11130;

import java.util.*;

public class OddLinkedList {

	public static void main(String[] args) {
		System.out.println(OddNumberLinkedList(10,20));

	}

    public static LinkedList OddNumberLinkedList(int m,int n)
	{
    	LinkedList al= new LinkedList();
    	for(int i=m; i<=n;i++) {
    		if(i%2==1)
    		{
    			al.add(i);
    		}
    	}
    	return al;
	}
}
