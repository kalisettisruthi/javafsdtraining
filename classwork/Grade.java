interface Gradable {
    void calculateGrade();
}

class Person {
    void introduce() {
        System.out.println("I am a Person");
    }
}

class Student extends Person implements Gradable {
    int marks;

    Student(int marks) {
        this.marks = marks;
    }

    public void calculateGrade() {
        if (marks >= 90)
            System.out.println("Grade: A");
        else if (marks >= 75)
            System.out.println("Grade: B");
        else if (marks >= 50)
            System.out.println("Grade: C");
        else
            System.out.println("Grade: F");
    }

    @Override
    void introduce() {
        System.out.println("I am a Student");
    }
}

class Teacher extends Person {
    @Override
    void introduce() {
        System.out.println("I am a Teacher");
    }
}

public class Grade {
    public static void main(String[] args) {
        Student s = new Student(85);
        s.calculateGrade();

        Person[] persons = {
            new Student(90),
            new Teacher()
        };

        for (Person p : persons) {
            p.introduce();
        }
    }
}