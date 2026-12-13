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
      Service s = new Service();
      Scanner skaner = new Scanner(System.in);

      System.out.print("Podaj imie studenta: ");
      String imie = skaner.nextLine();
      System.out.print("Podaj wiek studenta: ");
      int wiek = skaner.nextInt();

      s.addStudent(new Student(imie, wiek));

      Collection<Student> students = s.getStudents();
      for(Student current : students) {
        System.out.println(current.ToString());
      }
    } catch (IOException e) {
        System.out.println("Blad pliku: " + e.getMessage());
    }
  }
}