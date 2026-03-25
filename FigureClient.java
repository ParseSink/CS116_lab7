
public class FigureClient {

	public static void main(String[] args) {

		System.out.println("We start with testing the constructors and draw methods:");
		Circle c1 = new Circle();
		Circle c2 = new Circle(2, 3, 2);
		Square s1 = new Square();
		Square s2 = new Square(1, 5, 3);

		c1.draw();
		c2.draw();
		s1.draw();
		s2.draw();

		System.out.println("We can see that, the overriden draw methods in subclasses are called here.");
		System.out.println("*************************************************************************");

		System.out.println("The compareTo(Figure) methods are inherited to subclasses.");
		System.out.println("Since Circle and Square are Figure, we can compare the constructed Circles and Squares.");

		System.out.println("Circle c1 has a larger area than Square s1, so c1.compareTo(s1)"
				+ ((c1.compareTo(s1) > 0) ? ">0." : "ERROR!"));
		System.out.println("*************************************************************************");

		System.out.println("Objects c1,c2,s1,s2 are all Figures, so we can add them to an array of Figures:");
		Figure[] figures = { c1, c2, s1, s2 };

		System.out.println("Figure [] figures = {c1, c2, s1, s2}");
		System.out.println("We can reference each Figure object in this array using a for-each loop.");

		System.out.println("Can we get the coordinates of these Figures?");
		System.out.println("Yes, because the accessors to X and Y are defined in the superclass:");
		for (Figure f : figures) {
			System.out.println("(" + f.getX() + "," + f.getY() + ")");
		}

		System.out.println("*************************************************************************");
		System.out.println("Can we get the radius of figures[0]?");
		System.out.println("Please try to call \"System.out.println(figures[0].getRadius());\". ");
		System.out.println("You can find that the answer is no.");
		System.out.println("Even though we constructed c1 as it is a Circle object, but when it is referenced ");
		System.out.println("as a superclass type here, it cannot access methods defined in a subclass.");

	}

}
