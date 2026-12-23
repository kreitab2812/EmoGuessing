# LibraryManagementUET

Bài tập lớn môn Lập trình hướng đối tượng tại UET. Dự án mô phỏng thư viện quản lý sách, luận văn và người mượn bằng Java. Dữ liệu chỉ tồn tại trong bộ nhớ của mỗi phiên chạy.

## Chạy thử

Dùng JDK 17 và Maven 3.9.x. Maven tải JavaFX và JUnit ở lần chạy đầu. Chạy các lệnh tại thư mục có `pom.xml`.

**Thêm và xem sách trong terminal**

```sh
mvn compile
java -cp target/classes com.librarymanagementuet.Main --cli
```

Chọn `1` để nhập sách, ví dụ lần lượt nhập `B01`, `Java`, `An`, `2022`, `3`, `123`, `CNTT`. Chọn `2` để xem danh sách và `0` để thoát.

**Mở giao diện JavaFX**

```sh
mvn javafx:run
```

Màn hình đăng nhập là bản mẫu. Nút đăng nhập kiểm tra trường trống và hiển thị thông báo. Dự án chưa có xác thực, đăng ký hoặc khôi phục mật khẩu. Không nhập thông tin đăng nhập thật.

## Cấu trúc

Mã nguồn nằm trong [src/main/java/com/librarymanagementuet](src/main/java/com/librarymanagementuet).

| Thành phần | Trách nhiệm |
| --- | --- |
| `Main.java` | Chọn JavaFX mặc định hoặc CLI với `--cli`. |
| `model/` | `Document` là lớp trừu tượng. `Book` và `Thesis` ghi đè `getInfo()` và `updateDetails()`. `User` giữ danh sách đang mượn. |
| `service/LibraryManager.java` | Quản lý tài liệu và người dùng, tìm kiếm, mượn và trả. |
| `ui/cli/` | Nhận dữ liệu bàn phím và in danh sách. |
| `ui/gui/` | Khởi tạo cửa sổ JavaFX. Controller từng màn hình nằm trong gói riêng như `login/`. |

[Thư mục tài nguyên](src/main/resources/com/librarymanagementuet/ui/gui) dùng cùng đường dẫn gói với JavaFX. FXML và CSS đặt cạnh nhau trong `login/`, ảnh dùng chung nằm trong `images/`. Maven tạo kết quả biên dịch trong `target/`. Git bỏ qua thư mục này và cấu hình IDE cá nhân.

## Nghiệp vụ và giới hạn

Các chức năng quản lý người dùng, luận văn, tìm kiếm và mượn trả hiện có ở [LibraryManager](src/main/java/com/librarymanagementuet/service/LibraryManager.java). Có thể xem ví dụ sử dụng trong [LibraryManagerTest](src/test/java/com/librarymanagementuet/service/LibraryManagerTest.java). Hai giao diện chưa cung cấp đầy đủ các thao tác này.

- Mã tài liệu và mã người dùng có phạm vi riêng. Khi tra cứu, hệ thống bỏ khoảng trắng hai đầu và không phân biệt chữ hoa/thường.
- `quantity` là số bản còn có thể mượn. Mỗi người chỉ được giữ một bản của cùng mã tài liệu. Phải trả hết trước khi xóa người mượn hoặc tài liệu liên quan.
- Khi cập nhật tài liệu, dùng đúng loại và truyền số bản hiện có. Hàm cập nhật ghi đè số lượng.
- Các danh sách trả về là bản sao nhưng phần tử vẫn là đối tượng đang được quản lý. Gọi `borrowDocument` và `returnDocument` qua dịch vụ để giữ số lượng và danh sách mượn đồng bộ.

## Kiểm thử

```sh
mvn clean verify
```

Lệnh trên chạy kiểm thử nghiệp vụ và CLI, bỏ qua kiểm thử cần màn hình. Trên máy có giao diện đồ họa, dùng lệnh sau để kiểm tra thêm việc mở cửa sổ, nạp FXML, stylesheet, logo và xử lý nút bấm.

```sh
mvn clean verify -Dtest.gui=true
```
