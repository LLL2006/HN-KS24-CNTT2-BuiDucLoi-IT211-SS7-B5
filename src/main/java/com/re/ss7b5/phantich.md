Client
↓
Controller
- Nhận request
- Gọi Service
- Không xử lý logic phụ
  ↓
  AOP Aspect
- Ghi log giao dịch
- Kiểm tra tiền âm
- Kiểm tra địa chỉ ví
- Chặn giao dịch > 10000 USD
  ↓
  Service
- Chỉ chứa logic cốt lõi
- Cập nhật giao dịch
  ↓
  GlobalExceptionHandler
- Bắt exception
- Trả JSON lỗi chuẩn