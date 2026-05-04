package org.example.model;

import java.util.Objects;

public class Coach {
    //фамилия
    private final String surname;
    //имя
    private final String name;
    //отчество
    private final String middleName;

    public Coach(String surname, String name, String middleName) {
        this.surname = surname;
        this.name = name;
        this.middleName = middleName;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Coach coach = (Coach) o;
        return Objects.equals(surname, coach.surname) && Objects.equals(name, coach.name) && Objects.equals(middleName, coach.middleName);
    }

    @Override
    public String toString() {
        return "Coach{" +
                "surname='" + surname + '\'' +
                ", name='" + name + '\'' +
                ", middleName='" + middleName + '\'' +
                '}';
    }

    @Override
    public int hashCode() {
        int hash = 17;
        hash = hash * 13 + surname.hashCode();
        hash = hash * 13 + name.hashCode();
        hash = hash * 13 + middleName.hashCode();
        return hash;
    }
}
