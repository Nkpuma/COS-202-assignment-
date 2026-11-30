class Student {

    private String name;

    // Static counter
    private static int count = 0;

    // Constructor
    public Student(String name) {
        this.name = name;
        count++;
    }

    public String getName() {
        return name;
    }

    // Static method to return object count
    public static int getCount() {
        return count;
    }
}

public class StudentCounter {
    public static void main(String[] args) {

        Student student1 = new Student("John");
        Student student2 = new Student("Mary");
        Student student3 = new Student("Peter");
        Student student4 = new Student("Grace");
        Student student5 = new Student("David");

        System.out.println("Student 1: " + student1.getName());
        System.out.println("Student 2: " + student2.getName());
        System.out.println("Student 3: " + student3.getName());
        System.out.println("Student 4: " + student4.getName());
        System.out.println("Student 5: " + student5.getName());

        System.out.println("\nTotal number of Student objects created: "
                + Student.getCount());
    }
}