import java.util.Collection;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Service {

  private int klucz;

  public Service(int klucz) {
    this.klucz = klucz;
  }

  private String szyfrujCezarem(String tekst, int przesuniecie) {
    StringBuilder wynik = new StringBuilder();
    for (int i = 0; i < tekst.length(); i++) {
      char c = tekst.charAt(i);
      if (c >= 'a' && c <= 'z') {
        int shift = ((c - 'a' + przesuniecie) % 26 + 26) % 26;
        wynik.append((char) ('a' + shift));
      } else if (c >= 'A' && c <= 'Z') {
        int shift = ((c - 'A' + przesuniecie) % 26 + 26) % 26;
        wynik.append((char) ('A' + shift));
      } else if (c >= '0' && c <= '9') {
        int shift = ((c - '0' + przesuniecie) % 10 + 10) % 10;
        wynik.append((char) ('0' + shift));
      } else {
        wynik.append(c);
      }
    }
    return wynik.toString();
  }

  public void addStudent(Student student) throws IOException {
    FileWriter f = new FileWriter("db.txt", true);
    BufferedWriter b = new BufferedWriter(f);
    b.append(szyfrujCezarem(student.ToString(), klucz));
    b.newLine();
    b.close();
  }

  public Collection<Student> getStudents() throws IOException {
    ArrayList<Student> ret = new ArrayList<Student>();
    FileReader f = new FileReader("db.txt");
    BufferedReader reader = new BufferedReader(f);
    String line = "";
    while (true) {
      line = reader.readLine();
      if (line == null)
        break;
      if (line.trim().isEmpty())
        continue;
      String odszyfrowana = szyfrujCezarem(line, -klucz);
      ret.add(Student.Parse(odszyfrowana));
    }
    reader.close();
    return ret;
  }

public Student findStudentByName(String name) throws IOException {
    Collection<Student> students = getStudents();
    for (Student current : students) {
      if (current.GetName().equalsIgnoreCase(name)) {
        return current;
      }
    }
    return null;
  }

  private void saveStudents(Collection<Student> students) throws IOException {
    FileWriter f = new FileWriter("db.txt", false); // false = nadpisuje plik od zera
    BufferedWriter b = new BufferedWriter(f);
    for (Student student : students) {
      b.append(szyfrujCezarem(student.ToString(), klucz));
      b.newLine();
    }
    b.close();
  }

  public boolean removeStudent(String name, String lastName) throws IOException {
    Collection<Student> students = getStudents();
    ArrayList<Student> pozostali = new ArrayList<Student>();
    boolean usunieto = false;

    for (Student current : students) {
      if (current.GetName().equalsIgnoreCase(name) && current.GetLastName().equalsIgnoreCase(lastName)) {
        usunieto = true;
      } else {
        pozostali.add(current);
      }
    }

    if (usunieto) {
      saveStudents(pozostali);
    }
    return usunieto;
  }

  public boolean updateStudentAge(String name, String lastName, int newAge) throws IOException {
    Collection<Student> students = getStudents();
    boolean zaktualizowano = false;

    for (Student current : students) {
      if (current.GetName().equalsIgnoreCase(name) && current.GetLastName().equalsIgnoreCase(lastName)) {
        current.SetAge(newAge);
        zaktualizowano = true;
      }
    }

    if (zaktualizowano) {
      saveStudents(students);
    }
    return zaktualizowano;
  }
}