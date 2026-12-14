/*
Kod bazowy programu Commit4_0: 
• Program dodaje do prostej bazy danych (pliku db.txt) dane odnośnie Studentów.
• Studenci dodawani są w klasie Main.
• Wszyscy studenci są wypisywani na końcu klasy Main.
• Klasa Service obsługuje odczyt i zapis do pliku bazy danych.
• Klasa Student reprezentuje pojedynczego studenta (Imię, Wiek).
*/

import java.io.IOException;
import java.util.Collection;
import java.util.Scanner;

class Main {
  public static void main(String[] args) {
    try {
      Scanner skaner = new Scanner(System.in);
      System.out.print("Podaj klucz szyfru Cezara : ");
      int klucz = skaner.nextInt();
      skaner.nextLine();
      Service s = new Service(klucz);
      boolean dziala = true;

      while (dziala) {
        System.out.println("\n1 - Dodaj studenta");
        System.out.println("2 - Wypisz wszystkich studentow");
        System.out.println("3 - Wyszukaj studentow po nazwisku i wieku");
        System.out.println("4 - Filtruj studentow po przedziale wiekowym");
        System.out.println("5 - Policz liczbe studentow w bazie");
        System.out.println("6 - Wyszukaj studenta po imieniu");
        System.out.println("7 - Usun studenta");
        System.out.println("8 - Zaktualizuj dane studenta");
        System.out.println("0 - Wyjscie");
        System.out.print("Wybierz opcje: ");
        int wybor = skaner.nextInt();
        skaner.nextLine();

        switch (wybor) {
          case 1:
            System.out.print("Podaj imie studenta: ");
            String imie = skaner.nextLine();
            System.out.print("Podaj nazwisko studenta: ");
            String nazwisko = skaner.nextLine();
            System.out.print("Podaj wiek studenta: ");
            int wiek = skaner.nextInt();
            skaner.nextLine();
            System.out.print("Podaj date urodzenia : ");
            String dataUrodzenia = skaner.nextLine();
            s.addStudent(new Student(imie, nazwisko, wiek, dataUrodzenia));
            break;

          case 2:
            Collection<Student> students = s.getStudents();
            for (Student current : students) {
              System.out.println(current.ToString());
            }
            break;

          case 3:
            System.out.print("Podaj szukane nazwisko: ");
            String szukaneNazwisko = skaner.nextLine();
            System.out.print("Podaj szukany wiek: ");
            int szukanyWiek = skaner.nextInt();
            skaner.nextLine();

            Collection<Student> wszyscy = s.getStudents();
            boolean znaleziono = false;
            for (Student current : wszyscy) {
              if (current.Matches(szukaneNazwisko, szukanyWiek)) {
                System.out.println(current.ToString());
                znaleziono = true;
              }
            }
            if (!znaleziono) {
              System.out.println("Brak studentow spelniajacych kryteria.");
            }
            break;

          case 4:
            System.out.print("Podaj minimalny wiek: ");
            int minWiek = skaner.nextInt();
            System.out.print("Podaj maksymalny wiek: ");
            int maxWiek = skaner.nextInt();
            skaner.nextLine();

            Collection<Student> doFiltrowania = s.getStudents();
            boolean znalezionoWPrzedziale = false;
            for (Student current : doFiltrowania) {
              if (current.GetAge() >= minWiek && current.GetAge() <= maxWiek) {
                System.out.println(current.ToString());
                znalezionoWPrzedziale = true;
              }
            }
            if (!znalezionoWPrzedziale) {
              System.out.println("Brak studentow w podanym przedziale wiekowym.");
            }
            break;

          case 5:
            Collection<Student> listaDoPoliczenia = s.getStudents();
            System.out.println("Liczba studentow w bazie: " + listaDoPoliczenia.size());
            break;

          case 6:
            System.out.print("Podaj imie szukanego studenta: ");
            String szukaneImie = skaner.nextLine();
            Student znaleziony = s.findStudentByName(szukaneImie);
            if (znaleziony != null) {
              System.out.println("Znaleziono: " + znaleziony.ToString());
            } else {
              System.out.println("Nie znaleziono studenta o podanym imieniu.");
            }
            break;

          case 7:
            System.out.print("Podaj imie studenta do usuniecia: ");
            String imieDoUsuniecia = skaner.nextLine();
            System.out.print("Podaj nazwisko studenta do usuniecia: ");
            String nazwiskoDoUsuniecia = skaner.nextLine();

            if (s.removeStudent(imieDoUsuniecia, nazwiskoDoUsuniecia)) {
              System.out.println("Student zostal usuniety z bazy.");
            } else {
              System.out.println("Nie znaleziono takiego studenta.");
            }
            break;

          case 8:
            System.out.print("Podaj imie studenta: ");
            String imieDoZmiany = skaner.nextLine();
            System.out.print("Podaj nazwisko studenta: ");
            String nazwiskoDoZmiany = skaner.nextLine();
            System.out.print("Podaj nowy wiek: ");
            int nowyWiek = skaner.nextInt();
            skaner.nextLine();

            if (s.updateStudentAge(imieDoZmiany, nazwiskoDoZmiany, nowyWiek)) {
              System.out.println("Wiek studenta zostal zaktualizowany.");
            } else {
              System.out.println("Nie znaleziono takiego studenta.");
            }
            break;
            
          case 0:
            dziala = false;
            break;

          default:
            System.out.println("Nieprawidlowa opcja.");
            break;
        }
      }

    } catch (IOException e) {
      System.out.println("Blad pliku: " + e.getMessage());
    }
  }
}