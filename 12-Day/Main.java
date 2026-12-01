public class Main
{
	public static void main(String[] args) {
		StringBuilder text = new StringBuilder("Hello World");
		
		System.out.println(text);
		
		text.append(" - Katihar");
		System.out.println(text);
		
		text.insert(6, "Test ");
		System.out.println(text);
		
		text.replace(6, 10, "Car");
		System.out.println(text);
		
		text.replace(0,15, "Brainzima Innovation");
		System.out.println(text);
		
		text.delete(20,30);
		System.out.println(text);
		
	}
}
