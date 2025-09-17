package hello;

public class Raja {
	
	int x;
	String name="Saranya";
	
	public Raja ( int x) {
		this.x =x;

	}
	
	public void display() {
		System.out.println(x+"=======>"+name);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Raja ss=new Raja(99);
		ss.display();
		Raja ss1=new Raja(98);
		ss1.display();

	}

}
