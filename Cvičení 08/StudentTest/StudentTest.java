package cviceni7;

import static cviceni7.Student.readStudents;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.SortedSet;

class StudentTest {

    @TempDir
    Path tempDir;
    // JUnit při spuštění testovací metody provede následující:
    // 1. Vytvoří nový dočasný adresář na disku.
    // 2. Cestu k tomuto adresáři uloží do proměnné tempDir typu Path.
    // 3. Umožní ti v tomto adresáři vytvářet soubory a podadresáře.
    // 4. Po dokončení testu adresář včetně jeho obsahu automaticky odstraní.

    @Test
     void readStudents_shouldReadAllStudents() throws IOException {
        Path file = tempDir.resolve("students.txt");

        Files.writeString(file,
                "3;Novák;Petr\n" +
                        "1;Svoboda;Jan\n" +
                        "2;Dvořáková;Eva\n",
                Charset.forName("windows-1250"));

        SortedSet<Student> students = readStudents(file);
        assertEquals(3, students.size());
    }

    @Test
    void readStudents_shouldReadStudentData() throws IOException {
        Path file = tempDir.resolve("students.txt");

        Files.writeString(file,
                "1;Svoboda;Jan\n",
                Charset.forName("windows-1250"));

        Student student = readStudents(file).first();

        assertEquals(1, student.getUid());
        assertEquals("Jan", student.getJmeno());
        assertEquals("Svoboda", student.getPrijmeni());
    }

    @Test
    void readStudents_shouldSortStudents() throws IOException {
        Path file = tempDir.resolve("students.txt");

        Files.writeString(file,
                "3;Novák;Petr\n" +
                        "1;Svoboda;Jan\n" +
                        "2;Dvořáková;Eva\n",
                Charset.forName("windows-1250"));

        SortedSet<Student> students = readStudents(file);

        assertEquals(
                List.of("Dvořáková", "Novák", "Svoboda"),
                students.stream()
                        .map(Student::getPrijmeni)
                        .toList()
        );
    }

    @Test
    void readStudents_shouldReadWindows1250Characters()
            throws IOException {
        Path file = tempDir.resolve("students.txt");

        Files.writeString(file,
                "1;Černý;Jiří\n",
                Charset.forName("windows-1250"));

        Student student = readStudents(file).first();

        assertEquals("Jiří", student.getJmeno());
        assertEquals("Černý", student.getPrijmeni());
    }

    @Test
    void readStudents_shouldReturnEmptySet() throws IOException {
        Path file = tempDir.resolve("students.txt");

        Files.createFile(file);

        SortedSet<Student> students = readStudents(file);

        assertTrue(students.isEmpty());
    }

    @Test
    void readStudents_shouldReturnUnmodifiableSet()
            throws IOException {
        Path file = tempDir.resolve("students.txt");

        Files.writeString(file,
                "1;Svoboda;Jan\n",
                Charset.forName("windows-1250"));

        SortedSet<Student> students = readStudents(file);

        assertThrows(UnsupportedOperationException.class,
                () -> students.clear());
    }

    @Test
    void readStudents_shouldThrowExceptionForMissingFile() {
        Path file = tempDir.resolve("missing.txt");

        assertThrows(RuntimeException.class,
                () -> readStudents(file));
    }
}