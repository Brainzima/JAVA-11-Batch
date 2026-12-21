public class Main
{
    int num = 435;
	public static void main(String[] args) {
// 		System.out.println(num);
        Main obj = new Main();
        System.out.println(obj.num);  //accessing the variable from object
        
        System.out.println("Someone added 100 to the num.");
        System.out.println(obj.num+100);  // modifying the variable of object
	}
}