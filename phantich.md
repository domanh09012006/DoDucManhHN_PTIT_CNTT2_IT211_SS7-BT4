# So sánh @RestControllerAdvice và @AfterThrowing

| Tiêu chí                  | @RestControllerAdvice   | @AfterThrowing     |
|---------------------------|-------------------------|--------------------|
| Phạm vi hoạt động         | Tầng Web / Controller   | Tầng Service / AOP |
| Mục đích chính            | Xử lý HTTP Response lỗi | Ghi log/Audit lỗi  |
| Can thiệp JSON trả về     | Có                      | Không              |
| Tùy chỉnh status code     | Có                      | Không              |
| Ẩn StackTrace khỏi client | Có                      | Không trực tiếp    |
| Ghi log ngầm              | Hạn chế                 | Rất phù hợp        |
| Tách biệt business logic  | Có                      | Có                 |
| Phù hợp debug nội bộ      | Trung bình              | Tốt                |
| Phù hợp API chuẩn REST    | Rất tốt                 | Không phù hợp      |

---

# Lựa chọn giải pháp

## 1. @RestControllerAdvice dùng để:

- Gom xử lý exception toàn cục
- Trả JSON chuẩn cho Frontend
- Ẩn StackTrace nội bộ
- Trả HTTP Status phù hợp

Ví dụ:
{
"status": 404,
"message": "Không tìm thấy khóa học"
}

---

## 2. @AfterThrowing dùng để:

- Ghi log bí mật nội bộ
- Audit lỗi ở tầng Service
- Theo dõi exception để debug
- Không ảnh hưởng JSON trả về API

---

# Kết luận

Hai công cụ không thay thế nhau mà bổ sung cho nhau:

- @RestControllerAdvice xử lý giao tiếp với client
- @AfterThrowing xử lý logging nội bộ

Kết hợp cả hai giúp:

- API sạch
- Không lộ StackTrace
- Dễ debug
- Không làm rác tầng Service