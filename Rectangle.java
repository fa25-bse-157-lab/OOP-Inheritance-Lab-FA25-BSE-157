public class Rectangle extends Polygon {
	//ATTRIBUTES
	private int length, width;


	//CONSTRUCTORS
	Rectangle(){
		this(8);
	}
	Rectangle(int length){
		this(length, 4);
	}
	Rectangle(int length, int width){
		super(4);
		if (length > 0 && width > 0 && length > width){
			this.length = length;
			this.width = width;
		}
		else {
			this.length = 8;
			this.width = 4;
		}
	}
	
	
	//SETTERS
	public void setLength(int length){
		if (length > 0 && length > width)
			this.length = length;
	}
	public void setWidth(int width){
		if (width > 0 && width < length)
			this.width = width;
	}


	//GETTERS
	public int getLength(){
		return length;
	}
	public int getWidth(){
		return width;
	}


	//OTHER METHODS
	public String calculateArea(){
		return String.format("Area: %d", length * width);
	}
	public String calculatePerimeter(){
		return String.format("Perimeter: %d", 2 * length + 2 * width);
	}
	public String draw() {
		StringBuilder drawing = new StringBuilder();
		drawing.append("----------DRAWING----------\n");
		int t = super.getBorderThickness();

		for (int i = 0; i < width; i++) {
			for (int j = 0; j < length; j++) {
				if (i < t || i >= width - t || j < t || j >= length - t) {
					drawing.append("*");
				}
				else {
					drawing.append(" ");
				}
			}
			drawing.append("\n");
		}
		return drawing.toString();
	}
	

	//displayInfo() METHOD
	@Override
	public void displayInfo(){
		super.displayInfo();
		System.out.println(String.format("%s\nLength: %d\nWidth: %d", super.toString(), length, width));
	}


	//toString() METHOD
	@Override
	public String toString(){
		return String.format("%s\nLength: %d\nWidth: %d", super.toString(), length, width);
	}
}