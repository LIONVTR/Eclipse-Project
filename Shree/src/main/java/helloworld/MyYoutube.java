package helloworld;

public class MyYoutube {


	
	private void deletevideo(int a) {
		System.out.println("Deleted video = "+ a);
	}
	
	private void deletevideo(String a) {
		System.out.println("Deleted video = "+ a);
	}
	
	public static void main(String[] args) {
		MyYoutube abc = new MyYoutube();
		abc.deletevideo(123);
		abc.deletevideo("as");
	
	
			
		}
	}

