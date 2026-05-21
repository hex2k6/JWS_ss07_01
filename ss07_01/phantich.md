# Phân tích bài toán đo hiệu năng bằng AOP

## Vấn đề của cách làm hiện tại

Việc chèn thủ công `System.currentTimeMillis()` vào đầu và cuối mỗi phương thức gây ra hiện tượng lặp mã (Code Duplication), làm code trở nên rối và khó bảo trì.

## Nguyên tắc thiết kế bị vi phạm

### 1. Single Responsibility Principle (SRP)

`TransactionService` có nhiệm vụ chính là xử lý giao dịch ngân hàng. Tuy nhiên, class này còn phải thực hiện thêm việc đo thời gian và ghi log hiệu năng.

=> Một class đang có nhiều hơn một trách nhiệm, vi phạm nguyên tắc SRP.

### 2. Separation of Concerns (SoC)

Logic nghiệp vụ và logic đo hiệu năng bị trộn lẫn với nhau (Code Tangling).

Điều này làm:
- Khó bảo trì
- Khó mở rộng
- Khi cần thay đổi cách ghi log phải sửa ở nhiều nơi

## Giải pháp

Sử dụng Spring AOP với `@Around Advice` để tách riêng logic đo hiệu năng ra khỏi Service.

Aspect sẽ tự động:
- Chặn mọi phương thức trong package `re.ss07_01.service`
- Đo thời gian thực thi
- In log tên phương thức và thời gian chạy (ms)

Giúp code sạch hơn, tái sử dụng tốt hơn và dễ bảo trì.