package training.javacore.practice2;

/*
 * Ellipse không implement Resizable để thể hiện rằng không
 * phải mọi Shape đều bắt buộc phải có khả năng thay đổi kích thước.
 * Điều này phù hợp với nguyên tắc Interface Segregation:
 * chỉ những class thực sự cần hành vi resize mới implement interface.
 */
/*
 * Method resize() trả về object mới để giữ nguyên trạng thái của object ban đầu.
 * Cách làm này giúp tránh việc khi nhiều nơi cùng tham chiếu tới một object. 
 * Người gọi có thể lựa chọn sử dụng object cũ hoặc object mới sau khi resize.
 */
public interface Resizable {
	Shape resize(double factor);
}
