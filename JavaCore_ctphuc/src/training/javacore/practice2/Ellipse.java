package training.javacore.practice2;

import java.time.LocalDate;

public class Ellipse extends Shape {
	private double majorAxis;
	private double minorAxis;

	public Ellipse(double majorAxis, double minorAxis, Color color, double borderWidth, double x, double y,
			LocalDate createdAt) {
		super(color, borderWidth, x, y, createdAt);
		this.majorAxis = majorAxis;
		this.minorAxis = minorAxis;
	}

	@Override
	public String getName() {
		return "Ellipse";
	}

	@Override
	public double calcArea() {
		return Math.PI * majorAxis * minorAxis;
	}

	public double getMajorAxis() {
		return majorAxis;
	}

	public double getMinorAxis() {
		return minorAxis;
	}
}
