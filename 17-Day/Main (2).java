// accessing or modifying the another class in this class
public class Main
{
	public static void main(String[] args) {
        Tera obj = new Tera();
        obj.age = 70;
        System.out.println(obj.age);
        
        int rajik = obj.age + 60;
        System.out.println(rajik);
        
        // obj.fee = 5500;
        System.out.println(obj.fee);
        int rajikfee = obj.fee - 1000;
        
        System.out.println(rajikfee);
	}
}