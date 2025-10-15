
public class Pet {
	
	String name;
	int age;
	String type;
	
	
	Pet(String n, int a, String t){
		name = n;
		age = a;
		type = t;
	}
	
	void showInfo() {
		System.out.println(type +"の"+ name +"："+ age +"歳");
	}
	
}
