package java_assignment;

public class Stringusingswitch {

	public static void main(String[] args) {
		
		String day = "Sunday";
		
		switch(day){
			case "Monday":
				System.out.println("Start of the week");
				break;
			case "Friday":
				System.out.println("Almost weekend");
				break;
			case "Saturday":
			case "Sunday":
				System.out.println("Its weekend");
				break;
			default:
				System.out.println("Mid of the week");
		}
		
	

	}

}
