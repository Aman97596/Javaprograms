package ArrayandNumberPrograms;

public class SecondSmallestandSecondLargest {

	
		public static void main(String[] args) {

	        int[] arr = {10, 20, 5, 8, 20, 5};

	        int min = Integer.MAX_VALUE;
	        int secondMin = Integer.MAX_VALUE;

	        int max = Integer.MIN_VALUE;
	        int secondMax = Integer.MIN_VALUE;

	        for (int num : arr) {

	            // smallest & second smallest
	            if (num < min) {
	                secondMin = min;
	                min = num;
	            } else if (num < secondMin && num != min) {
	                secondMin = num;
	            }

	            // largest & second largest
	            if (num > max) {
	                secondMax = max;
	                max = num;
	            } else if (num > secondMax && num != max) {
	                secondMax = num;
	            }
	        }

	        // Handle edge cases
	        if (secondMin == Integer.MAX_VALUE || secondMax == Integer.MIN_VALUE) {
	            System.out.println("Not enough unique elements");
	        } else {
	            System.out.println("Second Smallest: " + secondMin);
	            System.out.println("Second Largest: " + secondMax);
	        }
	    }
	}

