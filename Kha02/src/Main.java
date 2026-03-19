//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner sc = new Scanner(System.in);

    try {
        int a, b;
        System.out.print("Moi ban nhap so luong nguoi dung: ");
        a = sc.nextInt();
        System.out.print("Moi ban nhap so luong nhom: ");
        b = sc.nextInt();

        int result = a / b;
        System.out.printf("Tong so nguoi cua moi nhom la %f", result);
    } catch (ArithmeticException e) {
        System.out.println("Khong the chia cho 0 !!!");
    } finally {
        System.out.println("\nTiep tuc chay chuong trinh...");
    }
}