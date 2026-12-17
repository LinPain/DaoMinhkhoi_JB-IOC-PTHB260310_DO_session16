# Bài tập 4 — Custom metadata trong log JSON

Trong `logback-spring.xml`, `LogstashEncoder` có block `customFields` để thêm hai thuộc tính cố định vào mỗi logging event:

```xml
<customFields>{"app_name":"order-service","env":"production"}</customFields>
```

Đầu ra sẽ gồm các field mặc định của encoder cùng với:

```json
{"app_name":"order-service","env":"production"}
```

## Chạy ứng dụng và xác nhận

Đặt file tại `src/main/resources/logback-spring.xml` trong ứng dụng Spring Boot, thêm dependency `net.logstash.logback:logstash-logback-encoder` như Bài 3, rồi chạy:

```bash
./gradlew bootRun
curl -i http://localhost:8080/test/log-exception
```

Mỗi dòng console cần là một JSON object có `app_name` và `env`. Dòng exception cũng có các metadata này cùng field `stack_trace` nếu đang dùng cấu hình encoder từ Bài 3.

Thư mục bài tập này chỉ chứa cấu hình, chưa có toàn bộ project để chạy kiểm chứng ở đây. Nếu đưa cùng controller demo lên production, hãy xóa endpoint test và đặt `env` theo Spring Profile/biến môi trường để không gắn nhãn production nhầm cho môi trường khác.

Tài liệu: [Logstash Logback Encoder — Global Custom Fields](https://github.com/logfellow/logstash-logback-encoder#global-custom-fields).
