void main() throws RuntimeException {
    Scanner sc = new Scanner(System.in);

    try {
        System.out.print("Moi ban nhap vao nam sinh cua minh: ");
        String input = sc.nextLine();

        int a = Integer.parseInt(input);
        int year = 2026;
        int age = year - a;

        System.out.printf("Tuoi cua ban la: %d", age);
    } catch (NumberFormatException e) {
        System.out.println("Vui long nhap nam sinh la so!!!");
    } finally {
        sc.close();
        System.out.println("Thực hiện dọn dẹp tài nguyên trong finally...");
    }
}
