class A{
	int i=10;
	A (){}
	A (int i){
		this.i=i;
	System.out.println("Parent class i="+i);
	}
}
class B extends A{
	int i=20;
	
	B(int i){
		super(i); 
	 
	System.out.println("child class i="+i);
	}
}
class Ex2{
	public static void main (String arys[]){
	B obj = new B(40);
	}
}

