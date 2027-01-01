package cviceni6;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Stream;

public class Student implements Comparable<Student> {

    @Override
    public int compareTo(Student s) {
        return getPrijmeni().compareTo(s.getPrijmeni());
    }

    private String jmeno, prijmeni;
    private int UID;

    private static void readStudentCourses(Path file,
                                           SortedMap<String, String> predmety,
                                           SortedMap<Integer, ArrayList<String>> studentiPredmety) {
        try (Stream<String> lines = Files.lines(file,
                Charset.forName("windows-1250"))) {
            List<String> linesList = lines.toList();
            Integer uid = Integer.parseInt(linesList.get(0));
            String separator = linesList.get(1);
            for (int i = 2; i < linesList.size(); i++) {
                String[] strArray = linesList.get(i).split(separator);
                String kodPredmetu = strArray[0];
                String nazevPredmetu = strArray[1];
                pridejPredmet(predmety, kodPredmetu, nazevPredmetu);
                pridejPredmetStudentovi(studentiPredmety, uid, kodPredmetu);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void pridejPredmetStudentovi(
            SortedMap<Integer, ArrayList<String>> studentiPredmety,
            Integer uid,
            String kodPredmetu) {
        if (!studentiPredmety.containsKey(uid)) {
            studentiPredmety.put(uid, new ArrayList<String>());
        }
        studentiPredmety.get(uid).add(kodPredmetu);
    }

    private static void pridejPredmet(SortedMap<String, String> predmety,
                                      String kodPredmetu, String nazevPredmetu) {
        if (!predmety.containsKey(kodPredmetu)) {
            predmety.put(kodPredmetu, nazevPredmetu);
        }
    }

    public static void readAllCourses(Path dir,
                                      SortedMap<String, String> predmety,
                                      SortedMap<Integer, ArrayList<String>> studentiPredmety) {
        try (Stream<Path> files = Files.list(dir)) {
            files.filter(file -> file.getFileName().toString().endsWith(".csv"))
                    .filter(file -> file.getFileName().toString().startsWith("predmety"))
                    .forEach(file -> readStudentCourses(file, predmety, studentiPredmety));

        } catch (IOException e) {
            System.out.println("Chyba: " + e.getMessage());
        }
    }

    public static SortedSet<Student> readStudents(Path path) {
        SortedSet<Student> sortedSet = new TreeSet<>();
        try (Stream<String> lines = Files.lines(path,
                Charset.forName("windows-1250"))) {
            List<String> linesList = lines.toList();
            for (String line : linesList) {
                String[] strArray = line.split(";");
                sortedSet.add(new Student(strArray[2], strArray[1],
                        Integer.parseInt(strArray[0])));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return Collections.unmodifiableSortedSet(sortedSet);
    }

    public static SortedSet<Student> readStudents2(Path path) {
        SortedSet<Student> sortedSet = new TreeSet<>();
        try (Stream<String> lines = Files.lines(path,
                Charset.forName("windows-1250"))) {
            lines.map(line -> line.split(";"))
                    .forEach(strArray -> sortedSet
                            .add(new Student(strArray[2], strArray[1],
                            Integer.parseInt(strArray[0]))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return Collections.unmodifiableSortedSet(sortedSet);
    }

    public Student(String jmeno, String prijmeni, int UID) {
        this.jmeno = jmeno;
        this.prijmeni = prijmeni;
        this.UID = UID;
    }

    @Override
    public String toString() {
        return "Student{" +
                "jmeno='" + jmeno + '\'' +
                ", prijmeni='" + prijmeni + '\'' +
                ", UID=" + UID +
                '}';
    }

    public String getJmeno() {
        return jmeno;
    }

    public String getPrijmeni() {
        return prijmeni;
    }

    public int getUID() {
        return UID;
    }


}
