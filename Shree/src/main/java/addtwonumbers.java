
public class addtwonumbers {

	int c; //instance variable
	
	void addtwonumbers(int a, int b) {
		int c = 5;
		System.out.println(this.c);
		
		System.out.println(a+b+this.c);
	}
	public static void main(String[] args) {
		addtwonumbers add = new addtwonumbers();
	
		add.addtwonumbers(10,5);
	}
}
