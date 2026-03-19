//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner sc = new Scanner(System.in);
    User user = new User();

    try {
        System.out.print("Moi ban nhap tuoi: ");
        int age = sc.nextInt();

        user.setAge(age);
        System.out.println("Tuoi cua ban la: " + user.getAge());
    } catch (InvalidAgeException e){
        System.out.println(e.getMessage());
    } finally {
        System.out.println("Tiep tuc chay chuong trinh...");
    }
}
