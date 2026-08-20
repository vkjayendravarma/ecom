
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

class Student {
        String name;
    String subject;
    int marks;
    public Student(String string, String string2, int i) {
        this.name = string;
        this.subject = string2;
        this.marks = i;
    }

    public int getMarks() {
        return marks;
    }

    public String getName() {
        return name;
    }

    public String getSubject() {
        return subject;
    }


    // constructor, getters
}

public class Test {

    public static void main(String[] args) {
        List<Integer> raaw = List.of(1, 2, 3, 4, 5);

        System.out.println(raaw.stream().filter((num) -> num % 2 != 0)
                .map((num) -> num * num)
                .reduce(0, (a, b) -> a + b));


                List<Student> students = Arrays.asList(
    new Student("Rahul", "Maths", 85),
    new Student("Priya", "Maths", 95),
    new Student("Amit", "Maths", 90),

    new Student("Rahul", "Physics", 88),
    new Student("Priya", "Physics", 82),
    new Student("Amit", "Physics", 94),

    new Student("Rahul", "Chemistry", 91),
    new Student("Priya", "Chemistry", 96),
    new Student("Amit", "Chemistry", 89),

    new Student("Rahul", "English", 78),
    new Student("Priya", "English", 85),
    new Student("Amit", "English", 92)
);

        Map<String, Student> toppers = students.stream()
        .collect(Collectors.groupingBy(
                Student::getSubject,
                Collectors.collectingAndThen(
                        Collectors.maxBy(Comparator.comparingInt(Student::getMarks)),
                        Optional::get
                )
        ));

    }
}