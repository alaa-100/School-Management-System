package model;

public class Student extends Person {
    private String email;
    private int age;

    public Student(int id, String name, String email, int age) {
        super(id, name);
        this.email = email;
        this.age = age;
    }

    public String getEmail() { return email; }
    public int getAge() { return age; }

    @Override
    public void displayInfo() {
        System.out.println(id + " | " + name + " | " + email + " | " + age);
    }
}
