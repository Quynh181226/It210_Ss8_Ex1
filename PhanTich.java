package com.Ss8.Ex1;

public class PhanTich {
//Bài 1: Lỗ hổng nhãn dán vận chuyển (Giao hàng rỗng)
//Phần 1 - Phân tích logic
//Việc hệ thống gặp lỗi khi vận hành thực tế xuất phát từ hai nguyên nhân chính:
//(1) Lỗi lọt khoảng trắng: Do code kiểm tra hiện tại chỉ sử dụng hàm .isEmpty() hoặc check null cơ bản. Trong khi đó, khoảng trắng vẫn được tính là một chuỗi có ký tự nên nó "lừa" được điều kiện chặn đó, dẫn đến dữ liệu không hợp lệ vẫn lọt xuống Database.
//(2) Lỗi 500 khi dùng Postman: Do hệ thống hiện tại chỉ mới thiết lập hàng rào chặn lỗi ở phía Frontend. Khi người dùng hoặc hacker sử dụng Postman để bypass (bỏ qua) giao diện và gửi request trực tiếp vào Backend, các logic phía dưới (ví dụ như lúc insert vào DB) không có cơ chế xử lý dữ liệu đầu vào nên mới văng lỗi "Internal Server Error" vì dữ liệu không hợp lệ.
//Phần 2 - Thực thi (Giải pháp Bean Validation JSR 380)
//Để giải quyết triệt để vấn đề này, ta nên sử dụng @NotBlank thay vì @NotNull. Điểm tiện lợi là @NotBlank sẽ tự động loại bỏ (trim) các khoảng trắng rồi mới kiểm tra xem chuỗi có thực sự chứa ký tự hay không.
}
