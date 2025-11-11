package org.example;

public class Abiturient {
    private int id;
    private String surname;
    private String name;
    private String patronymic;
    private String address;
    private String phone;
    private double averageGrade;

    public Abiturient(int id, String surname, String name, String patronymic,
                      String address, String phone, double averageGrade) {
        this.id = id;
        this.surname = surname;
        this.name = name;
        this.patronymic = patronymic;
        this.address = address;
        this.phone = phone;
        this.averageGrade = averageGrade;
    }

    public int getId() { return id; }
    public String getSurname() { return surname; }
    public String getName() { return name; }
    public String getPatronymic() { return patronymic; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
    public double getAverageGrade() { return averageGrade; }

    public void setId(int id) { this.id = id; }
    public void setSurname(String surname) { this.surname = surname; }
    public void setName(String name) { this.name = name; }
    public void setPatronymic(String patronymic) { this.patronymic = patronymic; }
    public void setAddress(String address) { this.address = address; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setAverageGrade(double averageGrade) { this.averageGrade = averageGrade; }

    @Override
    public String toString() {
        return String.format("ID: %d | %s %s %s | Адреса: %s | Телефон: %s | Середній бал: %.2f",
                id, surname, name, patronymic, address, phone, averageGrade);
    }
}
