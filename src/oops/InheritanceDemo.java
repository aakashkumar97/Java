package oops;

class A
{
 public void methodA()
 {
	 System.out.println("method A of class A");
 }
}
class B extends A
{
	public void methodB()
	{
		System.out.println("method B of class B");
	}
}
class C extends A
{
  public void methodC()
  {
	  System.out.println("method C of class C");
  }
}
public class InheritanceDemo extends B{

	public void printdetails()
	{
		System.out.println("i am java developer");
	}
	public static void main(String[] args) {
		
		InheritanceDemo ob =new InheritanceDemo();
		ob.methodA();
		ob.methodB();
		ob.printdetails();
		B ob1 = new B();
		ob1.methodA();
		A ob2 = new A();
		ob2.methodA();
		C ob3 =new C();
		ob3.methodA();
		ob3.methodC();
		
		
	}
}