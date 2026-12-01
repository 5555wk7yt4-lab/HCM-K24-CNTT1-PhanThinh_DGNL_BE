# Bài làm CinemaBox – Database + Backend

Họ tên:
Mã sinh viên:
Lớp:

## Pha 1 (không dùng AI)

Tự đánh dấu phần đã xong trước mốc 1 (chỉ để GV tham khảo, không thay cho kết quả chấm):

- [ ] I1  - [ ] I2  - [ ] I3  - [ ] Endpoint GET /api/bookings/{id}
- [ ] F1  - [ ] F2  - [ ] F3  - [ ] API khách hàng (tạo, xem, danh sách, validate, lỗi)

Ghi chú (nếu có):

## Pha 2 (được dùng AI)

### Cách bạn chống bán vượt số ghế khi nhiều người đặt cùng lúc

(2–5 câu: chọn cách nào, vì sao, đã kiểm chứng bằng gì)

Đã dùng khoá ghi pessimistic trên suất chiếu (`PESSIMISTIC_WRITE`) để đặt vé tuần tự trong transaction. Khi một request đang xử lý, request khác phải chờ và đọc lại số ghế còn mới. Sau khi thanh toán thành công mới lưu vé và trừ ghế; schema cũng chặn `available_seats` âm bằng CHECK.

### Cách bạn hoàn tác khi thanh toán lỗi

Thanh toán được gọi trước khi tạo vé và trước khi trừ ghế. `PaymentFailedException` được ném ra trong transaction `@Transactional`; không có thay đổi dữ liệu nào được lưu, nhờ đó số ghế và danh sách vé giữ nguyên.

### Test bạn đã viết (tên lớp, tên test, mỗi test kiểm tra điều gì)

- `BookingSafetyTest.thanhToanTuChoiThiKhongTaoVeVaKhongTruGhe`: đặt 5 vé với số tiền vượt hạn mức, kiểm tra trả `402 PAYMENT_FAILED`, ghế không đổi và không có vé CONFIRMED mới.

### Nhật ký dùng AI

| # | Bạn hỏi AI điều gì | AI gợi ý gì | Bạn giữ / sửa / bỏ, vì sao |
|---|---|---|---|
| 1 | Thiết kế API khách hàng, vé, xử lý lỗi và mapping DTO. | Sinh các lớp controller/service/repository/DTO và danh sách exception handler. | Giữ cấu trúc repository/service/DTO; tự kiểm tra bằng Gradle test và build. |
| 2 | Cách giữ ghế đúng khi nhiều request đặt vé cùng lúc và khi thanh toán thất bại. | Pessimistic lock, transaction rollback, kiểm tra ghế trước thanh toán và CHECK trong schema. | Giữ pessimistic lock và CHECK; đặt thanh toán trước thay đổi dữ liệu, sau đó viết test rollback đã chạy xanh. |
