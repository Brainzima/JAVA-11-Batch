public class Main
{
    String name;
    String course;
    int fee;
    
    public Main(String n, String c, int f){
        name = n;
        course = c;
        fee = f;
    }
     
	public static void main(String[] args) {
		Main obj = new Main("Rajik","BCA",500000000);
		System.out.println(obj.name);
		System.out.println(obj.course);
		System.out.println(obj.fee);
		
		Main anshu = new Main("Anshu","FullStack",9876543);
		System.out.println(anshu.name);
		System.out.println(anshu.course);
		System.out.println(anshu.fee);
	}
}
