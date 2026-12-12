CAMERA TIME - SOURCE v1.1

ĐÃ BỔ SUNG
- Danh sách tên được lưu bằng SharedPreferences, giữ lại sau khi đóng ứng dụng.
- Có thể thêm, sửa và xóa tên đang chọn.
- Khi dừng quay, app xử lý lại video bằng AndroidX Media3 Transformer.
- Tên, ngày giờ theo từng khung hình (dựa trên thời điểm bắt đầu quay) và tọa độ GPS được vẽ trực tiếp vào hình ảnh MP4.
- Video cuối cùng được lưu trong Movies/CameraTime.

LƯU Ý QUAN TRỌNG
- Đây là mã nguồn đã chỉnh sửa, chưa phải APK đã build hoặc đã kiểm thử trên Vivo X300 Pro.
- Sau khi dừng quay, cần chờ app ghép chữ xong mới có video cuối cùng trong thư viện.
- Quá trình ghép chữ cần tài nguyên xử lý và có thể mất thời gian tùy độ dài/độ phân giải video.
- Nếu Media3 hoặc SDK 37 không tải/build được trong môi trường Android Studio đang dùng, cần xem log build cụ thể để điều chỉnh.
- GPS dùng tọa độ vị trí gần nhất Android cung cấp; cần bật định vị và cấp quyền.

BUILD
Mở thư mục dự án trong Android IDE có hỗ trợ Gradle, Android SDK 37 và JDK tương thích.
Chạy Gradle Sync, sau đó Build > Assemble Debug.
APK debug thường nằm tại app/build/outputs/apk/debug/app-debug.apk.
