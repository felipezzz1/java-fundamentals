package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Pessoa implements Comparable<Pessoa> {
    private String name;
    private final LocalDate birthDate;

    public Pessoa(String name, LocalDate birthDate) {
        this.name = name;
        this.birthDate = birthDate;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public Integer calculateAge(){
        return LocalDate.now().compareTo(birthDate);
    }

    public String getFormattedBirthDate(LocalDate birthDate) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return birthDate.format(formatter);
    }

    @Override
    public int compareTo(Pessoa otherPerson) {
        return this.name.compareTo(otherPerson.getName());
    }
}
