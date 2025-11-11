package org.example;

import java.util.Arrays;
import java.util.Comparator;

public class git Main {

    public static void main(String[] args) {
        Abiturient[] abiturients = createAbiturients();

        System.out.println("=== a) Абітурієнти з іменем 'Христина' ===");
        printByName(abiturients, "Христина");

        System.out.println("\n=== b) Абітурієнти зі середнім балом вище 9.0 ===");
        printByAverageGrade(abiturients, 9.0);

        System.out.println("\n=== c) Топ 3 абітурієнти з найвищим середнім балом ===");
        printTopN(abiturients, 3);
    }

    public static Abiturient[] createAbiturients() {
        return new Abiturient[]{
                new Abiturient(1, "Поник", "Христина", "Андріївна", "Львів, вул. Стрийська, 1115Е", "0993912366", 8.4),
                new Abiturient(2, "Рожанський", "Ігор", "Романович", "Жирівка, вул. Центральна, 26", "09078542300", 9.5),
                new Abiturient(3, "Поник", "Марія", "Андріївна", "Львів, вул. Стрийська, 115Е", "06612981530", 7.8),
                new Abiturient(4, "Дубчак", "Ірина", "Степанівна", "Львів, вул. проспект Червоної Калини, 123", "0961282397", 9.9),
                new Abiturient(5, "Чіка", "Неля", "Михайлівна", "Львів, вул. Володимира Великого, 103", "0971284512", 8.9)
        };
    }

    public static void printByName(Abiturient[] list, String name) {
        for (Abiturient a : list) {
            if (a.getName().equalsIgnoreCase(name)) {
                System.out.println(a);
            }
        }
    }

    public static void printByAverageGrade(Abiturient[] list, double grade) {
        for (Abiturient a : list) {
            if (a.getAverageGrade() > grade) {
                System.out.println(a);
            }
        }
    }

    public static void printTopN(Abiturient[] list, int n) {
        Abiturient[] sorted = Arrays.copyOf(list, list.length);
        Arrays.sort(sorted, Comparator.comparingDouble(Abiturient::getAverageGrade).reversed());
        for (int i = 0; i < Math.min(n, sorted.length); i++) {
            System.out.println(sorted[i]);
        }
    }
}
