package training.javacore.practice2;

import java.time.LocalDate;

/*
 * Shape là abstract vì đây chỉ là lớp cha dùng để chứa các thuộc tính và hành vi chung của các loại hình.
 * Không có ý nghĩa tạo trực tiếp một đối tượng Shape, mà phải tạo các đối tượng cụ thể như Circle, Rectangle, Ellipse.
 */
public abstract class Shape {
	/*
	 * Trong code hiện tại, field nên thay bằng Enum là protected String color và
	 * sửa thành protected Color color. Nên dùng Enum cho color vì màu sắc là nhóm
	 * giá trị cố định nên dùng Enum cho color vì màu sắc là nhóm giá trị cố định.
	 * Code vẫn compile nhưng dữ liệu không nhất quán. Dùng Enum giúp giới hạn giá
	 * trị hợp lệ, tránh sai chính tả và làm code rõ nghĩa hơn.
	 */
	protected Color color;
	protected double borderWidth;
	protected double x;
	protected double y;
	protected LocalDate createdAt;

	public Shape(Color color, double borderWidth, double x, double y, LocalDate createdAt) {
		this.color = color;
		this.borderWidth = borderWidth;
		this.x = x;
		this.y = y;
		this.createdAt = createdAt;
	}

	// Return the name of the shape
	public abstract String getName();

	// Calculate the area of the shape

	/*
	 * calcArea() được khai báo abstract vì mỗi loại hình có công thức tính diện
	 * tích khác nhau. Do đó Shape không thể tự định nghĩa một công thức chung mà
	 * bắt buộc các lớp con phải cài đặt.
	 */
	public abstract double calcArea();

	// Calculate the distance from the shape to O(0, 0)

	/*
	 * calcDistance() sử dụng trực tiếp x và y của đối tượng Shape vì tọa độ đã được
	 * lưu sẵn trong thuộc tính của đối tượng. Điều này giúp tránh phải truyền lại
	 * tọa độ mỗi lần gọi hàm, đồng thời đảm bảo kết quả luôn tính dựa trên trạng
	 * thái hiện tại của đối tượng.
	 */
	public double calcDistance() {
		return Math.sqrt(x * x + y * y);
	}

	public Color getColor() {
		return color;
	}

	public double getBorderWidth() {
		return borderWidth;
	}

	public double getX() {
		return x;
	}

	public double getY() {
		return y;
	}

	public LocalDate getCreatedAt() {
		return createdAt;
	}

	@Override
	public String toString() {
		return "[" + getName() + "] color=" + color + " | area=" + String.format("%.2f", calcArea()) + " | distance="
				+ String.format("%.2f", calcDistance());
	}
}