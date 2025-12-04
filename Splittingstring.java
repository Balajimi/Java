package java_assignment;

public class Splittingstring {
	public static void main(String[] args) {
		String sent= "Java is a programming language";
	
		String[]words = sent.split(" ");
		
		System.out.println("Splitted words are:");
		for(int i = 0 ; i<words.length; i++) { 
			System.out.println(words[i]);
		}
	}
}
