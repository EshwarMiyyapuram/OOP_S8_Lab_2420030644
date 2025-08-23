//this is my own code to combined two(super keyword and inheritance)
package lab5;
class bcci {
public void cricketisgreat() {
	System.out.println("I love cricket");
}
}
class Dhoni extends bcci{
	public void cricketisgreat() {
		super.cricketisgreat();
		System.out.println("I love seeing dhoni playing helicopter shot");
	}
}
class Virat extends bcci{
	public void cricketisgreat() {
		System.out.println("I love seeing virat playing cover drive");
	}
}
public class Cricket{
	public static void main(String[] args) {
		Dhoni dhoni= new Dhoni();
		Virat virat= new Virat();
		dhoni.cricketisgreat();
		virat.cricketisgreat();
	}
}

