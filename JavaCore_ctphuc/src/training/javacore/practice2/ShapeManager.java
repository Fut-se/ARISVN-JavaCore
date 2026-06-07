package training.javacore.practice2;

import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;

public class ShapeManager {
	public static void main(String[] args) {
		List<Shape> shapes = List.of(new Circle(5, Color.RED, 1.0, 3, 4, LocalDate.of(2026, 1, 10)),
				new Rectangle(4, 6, Color.BLUE, 1.5, 1, 1, LocalDate.of(2026, 2, 15)),
				new Ellipse(3, 2, Color.RED, 2.0, 0, 5, LocalDate.of(2026, 3, 20)),
				new Circle(3, Color.GREEN, 1.0, 6, 8, LocalDate.of(2026, 4, 10)),
				new Rectangle(5, 5, Color.BLUE, 1.0, 2, 2, LocalDate.of(2026, 5, 5)),
				new Ellipse(4, 3, Color.YELLOW, 1.5, 4, 3, LocalDate.of(2026, 6, 1)));
		/*
		 * List<Shape> filteredShapes = filterByDateRange(shapes, LocalDate.of(2026, 2,
		 * 1), LocalDate.of(2026, 4, 30)); for (Shape shape : filteredShapes) {
		 * System.out.println(shape.getName() + ": " + shape.getCreatedAt()); }
		 */
		Circle circle = new Circle(5, Color.RED, 1.0, 3, 4, LocalDate.now());
		Circle newCircle = (Circle) circle.resize(2);
		System.out.println("Circle Area:");
		System.out.println("Original Area: " + String.format("%.2f", circle.calcArea()));
		System.out.println("Resized Area: " + String.format("%.2f", newCircle.calcArea()));
		Rectangle rectangle = new Rectangle(4, 6, Color.BLUE, 1.5, 1, 1, LocalDate.of(2026, 2, 15));
		Rectangle newRectangle = (Rectangle) rectangle.resize(3);
		System.out.println("Rectangle Area:");
		System.out.println("Original Area: " + String.format("%.2f", rectangle.calcArea()));
		System.out.println("Resized Area: " + String.format("%.2f", newRectangle.calcArea()));
	}

	// Method in area của từng shape ra console
	public static void printAreas(List<Shape> shapes) {
		for (Shape shape : shapes) {
			System.out.println(shape.getName() + ": " + String.format("%.2f", shape.calcArea()));
		}
	}

	// Method tính và in khoảng cách từ mỗi shape đến điểm O(0, 0) ra console
	public static void printDistances(List<Shape> shapes) {
		for (Shape shape : shapes) {
			System.out.println(shape.getName() + ": " + String.format("%.2f", shape.calcDistance()));
		}
	}

	// Method tìm và trả về shape có area lớn nhất

	/*
	 * Nếu danh sách null hoặc rỗng thì trả về null. Điều này giúp tránh lỗi
	 * IndexOutOfBoundsException khi truy cập phần tử đầu tiên.
	 */
	/*
	 * Chọn trả về null vì đây là cách đơn giản và phù hợp với ý nghĩa của method.
	 * Khi danh sách không có phần tử thì không tồn tại shape lớn nhất để trả về.
	 */
	public static Shape findLargestShape(List<Shape> shapes) {
		if (shapes == null || shapes.isEmpty()) {
			return null;
		}
		Shape largestShape = shapes.get(0);
		for (Shape shape : shapes) {
			if (shape.calcArea() > largestShape.calcArea()) {
				largestShape = shape;
			} else if (shape.calcArea() == largestShape.calcArea()) {
				if (shape.calcDistance() < largestShape.calcDistance()) {
					largestShape = shape;
				}
			}
		}
		return largestShape;
	}

	// Method đếm và trả về số lượng Circle trong list
	public static int countCircles(List<Shape> shapes) {
		int count = 0;
		for (Shape shape : shapes) {
			if ("Circle".equals(shape.getName())) {
				count++;
			}
		}
		return count;
	}

	// Method trả về list các shape có distance đến O(0, 0) nhỏ hơn hoặc bằng r
	public static List<Shape> filterWithinRadius(List<Shape> shapes, double r) {
		List<Shape> result = new ArrayList<>();
		for (Shape shape : shapes) {
			if (shape.calcDistance() <= r) {
				result.add(shape);
			}
		}
		return result;
	}

	// Overload method filterWithinRadius()
	public static List<Shape> filterWithinRadius(List<Shape> shapes, double r, boolean excludeBoundary) {
		List<Shape> result = new ArrayList<>();
		for (Shape shape : shapes) {
			if (excludeBoundary) {
				if (shape.calcDistance() < r) {
					result.add(shape);
				}
			} else {
				if (shape.calcDistance() <= r) {
					result.add(shape);
				}
			}
		}
		return result;
	}

	// Method printShapeReport()

	/*
	 * Method được chọn để tái sử dụng trong các method ở câu 3 là method
	 * countCircles()
	 */
	/*
	 * Chọn tái sử dụng method countCircles() vì output in ra cần thông tin số lượng
	 * shape theo từng loại. Method countCircles() đã xử lý việc đếm Circle trong
	 * list, nên có thể dùng lại thay vì viết lại logic đếm Circle.
	 */
	public static void printShapeReport(List<Shape> shapes) {
		int circleCount = countCircles(shapes);
		int rectangleCount = 0;
		int ellipseCount = 0;
		double circleArea = 0;
		double rectangleArea = 0;
		double ellipseArea = 0;
		for (Shape shape : shapes) {
			if (shape instanceof Circle) {
				circleArea += shape.calcArea();
			} else if (shape instanceof Rectangle) {
				rectangleCount++;
				rectangleArea += shape.calcArea();
			} else if (shape instanceof Ellipse) {
				ellipseCount++;
				ellipseArea += shape.calcArea();
			}
		}
		System.out.println("Shape     | Count | Avg Area");
		if (circleCount > 0) {
			System.out.println(
					"Circle    | " + circleCount + "     | " + String.format("%.2f", circleArea / circleCount));
		}
		if (rectangleCount > 0) {
			System.out.println("Rectangle | " + rectangleCount + "     | "
					+ String.format("%.2f", rectangleArea / rectangleCount));
		}
		if (ellipseCount > 0) {
			System.out.println(
					"Ellipse   | " + ellipseCount + "     | " + String.format("%.2f", ellipseArea / ellipseCount));
		}
	}

	// Method mới countShapes được refactor từ method countCircles

	/*
	 * Refactor theo hướng tổng quát hóa logic đếm shape. Thay vì chỉ hỗ trợ đếm
	 * Circle, tạo một method dùng chung nhận vào tên shape cần đếm.
	 */
	/*
	 * Trade-off giữa cách cũ và cách mới là cách cũ đơn giản, dễ đọc nhưng bị
	 * hardcode cho Circle. Nếu cần đếm Rectangle, Ellipse hoặc các loại shape mới
	 * thì phải viết thêm nhiều method tương tự, gây lặp code. Còn cách mới giúp tái
	 * sử dụng logic đếm cho mọi loại shape, giảm trùng lặp mã nguồn và dễ mở rộng
	 * hơn khi hệ thống có thêm các lớp shape mới.
	 */
	public static int countShapes(List<Shape> shapes, String shapeName) {
		int count = 0;
		for (Shape shape : shapes) {
			if (shapeName.equals(shape.getName())) {
				count++;
			}
		}
		return count;
	}

	// Method filterByDateRange() để lọc các shape được tạo trong khoảng thời gian
	public static List<Shape> filterByDateRange(List<Shape> shapes, LocalDate from, LocalDate to) {
		List<Shape> result = new ArrayList<>();

		for (Shape shape : shapes) {
			LocalDate createdAt = shape.getCreatedAt();

			if ((createdAt.isEqual(from) || createdAt.isAfter(from))
					&& (createdAt.isEqual(to) || createdAt.isBefore(to))) {
				result.add(shape);
			}
		}

		return result;
	}

	//
}
