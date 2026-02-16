# THIẾT KẾ API RESTFUL – QUẢN LÝ NHÂN SỰ

## 1. Lý do lựa chọn REST thay vì SOAP

Trong ứng dụng Quản lý nhân sự, lựa chọn kiến trúc REST thay vì SOAP vì REST đơn giản, linh hoạt và dễ mở rộng.
REST sử dụng các phương thức HTTP chuẩn như GET, POST, PUT, DELETE và thường trao đổi dữ liệu dưới dạng JSON – một định dạng nhẹ, dễ đọc và dễ xử lý.

So với SOAP sử dụng XML phức tạp và yêu cầu nhiều quy tắc nghiêm ngặt, REST giúp cải thiện hiệu năng, giảm dung lượng dữ liệu truyền tải và phù hợp hơn với các ứng dụng Web và Mobile hiện đại.

Vì vậy, REST là kiến trúc phù hợp cho hệ thống Quản lý nhân sự.

---

## 2. Thiết kế API RESTful cho tài nguyên Employee

### Nguyên tắc đặt tên Endpoint
- Sử dụng danh từ
- Sử dụng số nhiều
- Không dùng động từ trong URL
- Hành động được xác định bằng HTTP Method

### Bảng thiết kế API

| HTTP Method | Endpoint | Mô tả |
|------------|----------|------|
| GET | /employees | Lấy danh sách tất cả nhân viên |
| GET | /employees/{id} | Lấy thông tin nhân viên theo ID |
| POST | /employees | Tạo mới nhân viên |
| PUT | /employees/{id} | Cập nhật thông tin nhân viên |
| DELETE | /employees/{id} | Xóa nhân viên |

---

### Ví dụ Endpoint đúng chuẩn REST
- GET /employees
- POST /employees

### Ví dụ Endpoint không đúng
- GET /getAllEmployees
- POST /createEmployee