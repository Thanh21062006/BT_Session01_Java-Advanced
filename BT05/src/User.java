public class User {
    private int age;

    public User() {
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) throws InvalidAgeException{
        if (age < 0) {
            throw new InvalidAgeException("Tuoi khong the nho hon 0!");
        }
        this.age = age;
        System.out.println("Them tuoi thanh cong");
    }
}
