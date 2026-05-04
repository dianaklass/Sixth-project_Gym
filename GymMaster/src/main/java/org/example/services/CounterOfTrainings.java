package org.example.services;

import org.example.model.Coach;

public class CounterOfTrainings {
    Coach coach;
    int countOfTrainings;


    public CounterOfTrainings(Coach coach, int countOfTrainings) {
        this.coach = coach;
        this.countOfTrainings = countOfTrainings;

    }

    public int getCountOfTrainings() {
        return countOfTrainings;
    }


    public Coach getCoach() {
        return coach;
    }


}
