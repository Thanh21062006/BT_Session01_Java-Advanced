public class User {
    private int age;

    public User() {
    }

    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Tuoi phai lon hon 0!!!");
        }
        this.age = age;
        System.out.println("Them tuoi thanh cong");
    }

    public int getAge() {
        return age;
    }
}
