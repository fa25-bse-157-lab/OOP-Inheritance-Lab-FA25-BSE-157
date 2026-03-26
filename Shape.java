public class Shape {
	//ATTRIBUTES
	private String color;
	private int borderThickness;

	//CONSTRUCTOR
	Shape(){
		this("WHITE");
	}
	Shape(String color){
		this(color, 1);
	}
	Shape(String color, int borderThickness){
		this.color = color;
		this.borderThickness = borderThickness;
	}


	//SETTERS
	public void setColor(String color){
		this.color = color;
	}
	public void setBorderThickness(int borderThickness){
		this.borderThickness = borderThickness;
	}
		
	
	//GETTERS
	public String getColor(){
		return color;
	}
	public int getBorderThickness(){
		return borderThickness;
	}
	

	//displayInfo() METHOD
	public void displayInfo(){
		System.out.println(String.format("----------INFORMATION----------\nColor: %s\nBorder Thickness: %d", color, borderThickness));
	}


	//toString() METHOD
	public String toString(){
		return String.format("Color: %s\nBorder Thickness: %d", color, borderThickness);
	}
}