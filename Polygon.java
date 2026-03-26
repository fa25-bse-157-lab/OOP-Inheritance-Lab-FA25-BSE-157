public class Polygon extends Shape {
	//ATTRIBUTE
	private int sidesCount;

	//CONSTRUCTORS
	Polygon(){
		this(3);
	}
	Polygon(int sidesCount){
		super();
		this.sidesCount = sidesCount;
	}


	//SETTER
	public void setSidesCount(int sidesCount){
		this.sidesCount = sidesCount;
	}


	//GETTER
	public int getSidesCount(){
		return sidesCount;
	}


	//displayInfo() METHOD
	@Override
	public void displayInfo(){
		super.displayInfo();
		System.out.println(String.format("%s\nSides Count: %d", super.toString(), sidesCount));
	}


	//toString() METHOD
	@Override
	public String toString(){
		return String.format("%s\nSides Count: %d", super.toString(), sidesCount);
	}

}