class Student {

    private String name;
    private String matricNumber;
    private double score;

    // Constructor
    public Student(String name, String matricNumber, double score) {
        this.name = name;
        this.matricNumber = matricNumber;
        this.score = score;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getMatricNumber() {
        return matricNumber;
    }

    public double getScore() {
        return score;
    }

    // toString method
    public String toString() {
        return "Name: " + name +
               "\nMatric Number: " + matricNumber +
               "\nScore: " + score;
    }
}

public class StudentDemo {
    public static void main(String[] args) {

        Student student1 = new Student("John", "FUW001", 85);
        Student student2 = new Student("Mary", "FUW002", 78);
        Student student3 = new Student("Peter", "FUW003", 90);
        Student student4 = new Student("Grace", "FUW004", 65);
        Student student5 = new Student("David", "FUW005", 72);

        System.out.println(student1);
        System.out.println();

        System.out.println(student2);
        System.out.println();

        System.out.println(student3);
        System.out.println();

        System.out.println(student4);
        System.out.println();

        System.out.println(student5);
    }
}