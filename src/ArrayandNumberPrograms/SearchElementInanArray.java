package ArrayandNumberPrograms;

import java.util.Scanner;

public class SearchElementInanArray {

	public static void main(String[] args) {
		int [] a= {2, 3, 5, 56, 56, 6, 3 , 9, 2 ,8 , 3, 5 , 7};
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the Element ");
		int element=sc.nextInt();
		
		Boolean found=false;
		
		for(int i=0;i<a.length;i++)
		{
			if(element==a[i])
			{
				System.out.print("Element is found at :" +i);
				found=true;
			}
		}
			if(!found)
			{
				System.out.print("Searched Element not found");
			}
			sc.close();
		}

	}


