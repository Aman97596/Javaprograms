package ArrayandNumberPrograms;

public class SortingArrayWithSortingProperty {

	
		 public static void main(String[] args)
		    {
		     int[] a={3,7,2,68, 34};
		     
		     for(int i=0;i<a.length;i++)
		     {
		         for(int j=i+1;j<a.length;j++){
		             if(a[i]>a[j])
		             {
		                 int temp=a[i];
		                 a[i]=a[j];
		                 a[j]=temp;
		             }
		         }
		     }
		     for(int num:a)
		     {
		         System.out.print(num + " ");
		     }
		    }

	}


