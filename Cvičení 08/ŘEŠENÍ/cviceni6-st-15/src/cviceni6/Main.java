package cviceni6;

import java.nio.file.Path;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Path dir = Path.of("C:/Users/petrj/Downloads/CSV");
        Path file = dir.resolve("studenti.csv");

        SortedSet<Student> studentsSortedSet = Student.readStudents2(file);
        SortedMap<String, String> predmety = new TreeMap<>();
        SortedMap<Integer, ArrayList<String>> studentiPredmety = new TreeMap<>();
        Student.readAllCourses(dir, predmety, studentiPredmety);

        // Výpis studentů - varianta 1
        /*
        for (Student s: studentsSortedSet) {
            System.out.println(s);
            List<String> kodyPredmetu = studentiPredmety.get(s.getUID());
            for (String kod: kodyPredmetu) {
                System.out.println("     " + predmety.get(kod));
            }
        }
        */

        // Výpis studentů - varianta 2
        studentsSortedSet.stream().forEach(student -> {
            System.out.println(student);
            studentiPredmety.get(student.getUID()).stream()
                    .map(predmety::get)
                    .forEach(nazev -> System.out.println("     " + nazev));
        });
    }
}