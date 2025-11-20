import java.util.ArrayList;
import java.util.List;


class Person {
    private String lastName;
    private String firstName;
    private int age;

    public Person(String lastName, String firstName, int age) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.age = age;
    }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String printInfo() {
        return "Людина " + lastName + " " + firstName + ", вік: " + age;
    }
}

class Student extends Person {
    private String group;
    private int studentId;


    public Student(String lastName, String firstName, int age, String group, int studentId) {
        super(lastName, firstName, age);
        this.group = group;
        this.studentId = studentId;
    }


    public String getGroup() { return group; }
    public void setGroup(String group) { this.group = group; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }


    @Override
    public String printInfo() {
        return "Студент групи " + group + " " + getLastName() + " " + getFirstName() +
                ", вік: " + getAge() + ". Номер студентського квитка: " + studentId;
    }
}


class Lecturer extends Person {
    private String department;
    private double salary;


    public Lecturer(String lastName, String firstName, int age, String department, double salary) {
        super(lastName, firstName, age); // Виклик конструктора батьківського класу
        this.department = department;
        this.salary = salary;
    }


    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }


    @Override
    public String printInfo() {
        return "Викладач кафедри " + department + " " + getLastName() + " " + getFirstName() +
                ", вік: " + getAge() + ". Зарплата: " + String.format("%.2f", salary);
    }
}


public class Main {
    public static void main(String[] args) {





        Person p1 = new Person("Коваль", "Іван", 45);
        Person s1 = new Student("Петренко", "Олексій", 20, "КІ-301", 12345);
        Person l1 = new Lecturer("Григорович", "Світлана", 55, "Прикладної математики", 35000.50);
        Person s2 = new Student("Сидоренко", "Марина", 19, "КІ-202", 54321);

        Person[] universityStaff = {p1, s1, l1, s2};




        for (Person item : universityStaff) {
            System.out.println(item.printInfo());
        }


    }
}