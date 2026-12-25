package model;

public class Teacher extends Person {
    private String specialization;

    public Teacher(int id, String name, String specialization) {
        super(id, name);
        this.specialization = specialization;
    }
    
    public String getSpecialization() {
        return specialization;
    }
    
    @Override
    public void displayInfo() {
        System.out.println(id + " | " + name + " | " + specialization);
    }
}
