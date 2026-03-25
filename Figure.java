public class Figure {
	private int x;
	private int y;
	private static final int DEFAULT_COORDINATE = 0;

	public Figure() {
		setX(DEFAULT_COORDINATE);
		setY(DEFAULT_COORDINATE);
	}

	public Figure(int startX, int startY) {
		setX(startX);
		setY(startY);
	}

	public int getX() {
		return x;
	}

	public void setX(int newX) {
		x = newX;
	}

	public int getY() {
		return y;
	}

	public void setY(int newY) {
		y = newY;
	}
	
	public double getArea() {
		return 0;
	}
	
	public int compareTo(Figure that) {
		if(this.getArea() - that.getArea() > 0) {
			return 1;
		} else if (this.getArea() - that.getArea() < 0) {
			return -1;
		} else {
			return 0;
		}
	}

	public void draw() {}

}