//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    try {
        System.out.println("Bắt đầu chương trình...");
        processUserData();
    } catch (IOException e) {
        System.out.println("Da xay ra loi: " + e.getMessage());
    } finally {
        System.out.println("Tiếp tục chạy chương trình...");
    }
}

public static void saveToFile() throws IOException{
    System.out.println("Method C: Đang lưu file...");

    throw new IOException("Lỗi khi ghi file!");
}

public static void processUserData() throws IOException {
    System.out.println("Method B: Đang xử lí dữ liệu người dùng...");
    saveToFile();
}
