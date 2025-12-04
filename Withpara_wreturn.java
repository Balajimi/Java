package java_assignment;

public class Withpara_wreturn {
	public  int addnumbers(int a, int b) {
		return a+b;
	}

	public static void main(String[] args) {
		Withpara_wreturn add = new Withpara_wreturn ();;
		int result = add.addnumbers(5, 5);
		
		System.out.println(result);
	

	}

}
