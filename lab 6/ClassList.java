class Student {

    private String name;
    private double score;

    public Student(String name, double score) {
        this.name = name;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public double getScore() {
        return score;
    }
}

public class ClassList {
    public static void main(String[] args) {

        Student[] students = new Student[10];

        students[0] = new Student("John", 85);
        students[1] = new Student("Mary", 78);
        students[2] = new Student("Peter", 92);
        students[3] = new Student("Grace", 65);
        students[4] = new Student("David", 88);
        students[5] = new Student("Sarah", 75);
        students[6] = new Student("James", 80);
        students[7] = new Student("Esther", 95);
        students[8] = new Student("Paul", 70);
        students[9] = new Student("Ruth", 82);

        double sum = 0;

        Student highest = students[0];

        for (int i = 0; i < students.length; i++) {

            sum += students[i].getScore();

            if (students[i].getScore() > highest.getScore()) {
                highest = students[i];
            }
        }

        double average = sum / students.length;

        System.out.println("Student with the Highest Score:");
        System.out.println("Name: " + highest.getName());
        System.out.println("Score: " + highest.getScore());

        System.out.println("\nClass Average: " + average);
    }
}