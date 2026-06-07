package training.javacore.practice2;

import java.time.LocalDate;

public class Rectangle extends Shape implements Resizable {
	private double width;
	private double height;

	public Rectangle(double width, double height, Color color, double borderWidth, double x, double y,
			LocalDate createdAt) {
		super(color, borderWidth, x, y, createdAt);
		this.width = width;
		this.height = height;
	}

	@Override
	public String getName() {
		return "Rectangle";
	}

	@Override
	public double calcArea() {
		return width * height;
	}

	public double getWidth() {
		return width;
	}

	public double getHeight() {
		return height;
	}

	/*
	 * Rectangle được override toString() vì ngoài các thông tin chung như màu sắc,
	 * diện tích và khoảng cách, hình chữ nhật còn có hai thuộc tính đặc trưng là
	 * width và height. Các thông tin này giúp mô tả đối tượng đầy đủ hơn khi in ra
	 * màn hình.
	 */
	/*
	 * Circle và Ellipse không bắt buộc phải override toString() vì format chung
	 * trong Shape đã thể hiện được các thông tin quan trọng: tên shape, màu sắc,
	 * diện tích và khoảng cách đến gốc tọa độ.
	 *
	 * Trong phạm vi yêu cầu hiện tại, các thuộc tính riêng như radius, majorAxis
	 * hay minorAxis chưa cần hiển thị nên có thể sử dụng trực tiếp implementation
	 * của Shape để tránh trùng lặp code.
	 */
	@Override
	public String toString() {
		return "[" + getName() + "] " + "color=" + color + " | width=" + width + " | height=" + height + " | area="
				+ String.format("%.2f", calcArea()) + " | distance=" + String.format("%.2f", calcDistance());
	}

	@Override
	public Shape resize(double factor) {
		return new Rectangle(width * factor, height * factor, color, borderWidth, x, y, createdAt);
	}
}
