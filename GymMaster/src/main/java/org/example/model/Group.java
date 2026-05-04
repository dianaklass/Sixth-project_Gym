package org.example.model;

import org.example.enums.Age;

import java.util.Objects;

public class Group {
    private final String title;
    //тип (взрослая или детская)
    private final Age age;
    //длительность (в минутах)
    private final int duration;

    public Group(String title, Age age, int duration) {
        this.title = title;
        this.age = age;
        this.duration = duration;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Group group = (Group) o;
        return duration == group.duration && Objects.equals(title, group.title) && age == group.age;
    }

    @Override
    public String toString() {
        return "Group{" +
                "title='" + title + '\'' +
                ", age=" + age +
                ", duration=" + duration +
                '}';
    }

    @Override
    public int hashCode() {
        int hash = 17;
        hash = hash * 15 + title.hashCode();
        hash = hash * 15 + age.hashCode();
        hash += duration;
        return hash;
    }
}
