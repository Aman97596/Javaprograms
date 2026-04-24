package ArrayandNumberPrograms;

public class MinimumandLargestNumberOfArray {

	public static void main(String[] args) {
		int[] a= {2, 45, 56, 78, 89}; 
		
		int min=a[0];
		int max=a[0];
		
		for(int i=1; i<a.length;i++) {
			if(a[i]<min) {
				min=a[i];
			}
				if(a[i]>max)
				{
					max=a[i];
				}
			}
		System.out.println("Maximum " + max);
		System.out.println("Minimum " + min);
		}
	
	

	}


