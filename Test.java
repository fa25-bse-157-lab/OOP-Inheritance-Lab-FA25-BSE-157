public class Test {
	public static void main(String[] args){

		Shape s1 = new Shape();
		Polygon p1 = new Polygon();
		Rectangle r1 = new Rectangle();
		System.out.println("\n\n-----Shape Object-----\n" + s1 + "\n\n-----Polygon Object-----\n" + p1 + "\n\n-----Rectangle Object-----\n" + r1);

		r1.setBorderThickness(2);
		r1.setLength(16);
		r1.setWidth(8);
		System.out.println(r1.draw());

		s1.displayInfo();
		p1.displayInfo();
		r1.displayInfo();

		System.out.println("\n\n-----Shape Object-----\n" + s1 + "\n\n-----Polygon Object-----\n" + p1 + "\n\n-----Rectangle Object-----\n" + r1);

		r1.setBorderThickness(3);
		r1.setLength(27);
		r1.setWidth(11);
		System.out.println(r1.draw());

		System.out.println(r1.calculatePerimeter() + "\n" + r1.calculateArea());

		System.out.println(p1.getColor());
	}
}