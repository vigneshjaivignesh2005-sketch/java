package day9;
interface Animal
{
	void Sound();
	default void main()
	{
		System.out.println("Runing");
	}
	static void eat()
	{
		System.out.println("Eating");
	}
}
class dog implements Animal
{
	public void Sound()
	{
		System.out.println("Bow");
	}
}
public class abstractdog {
	public static void main(String[] args) {
		dog obj=new dog();
		obj.Sound();
	}
}