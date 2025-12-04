package java_assignment;

public class Largestarray {
	int []numbers = {10,20,50,80,100};
	int largest = numbers [0];
	
	public static void main(String[] args) {
		
		
		int []numbers = {10,20,50,80,100};
		int largest = numbers [0];
		
		for (int i= 1 ; i <numbers.length; i++) {
			if (numbers[i] >largest ) {
				largest = numbers[i];
			}
		}
		System.out.println("The largest number is : " +largest);
		
		
	}

}
