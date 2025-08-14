package day8;

public class thismethod {
	void display()
	{
		System.out.println("Hello display");
	}
	void show()
	{
		this.display();
		System.out.println("Hello show");
	}
	public static void main(String[] args)
	{
		thismethod obj=new thismethod();
		obj.show();
	}
}
