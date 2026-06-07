package training.javacore.practice2;

import java.time.LocalDate;

public class Circle extends Shape implements Resizable {
	private double radius;

	public Circle(double radius, Color color, double borderWidth, double x, double y, LocalDate createdAt) {
		super(color, borderWidth, x, y, createdAt);
		this.radius = radius;
	}

	@Override
	public String getName() {
		return "Circle";
	}

	@Override
	public double calcArea() {
		return Math.PI * radius * radius;
	}

	public double getRadius() {
		return radius;
	}

	@Override
	public Shape resize(double factor) {
		return new Circle(radius * factor, color, borderWidth, x, y, createdAt);
	}
}
