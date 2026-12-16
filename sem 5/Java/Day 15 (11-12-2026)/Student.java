package pec.sem_5.day15;

public class Student {
    int id;
    String name;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Name is : " + name + " Id is : " + id;
    }

    public static void main(String[] args) {
        Student s = new Student(2, "victor van");
        System.out.println(s);
    }
}
