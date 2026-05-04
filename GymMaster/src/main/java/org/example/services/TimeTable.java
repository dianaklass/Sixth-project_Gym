package org.example.services;

import org.example.enums.DayOfWeek;
import org.example.model.Coach;
import org.example.model.TimeOfDay;
import org.example.model.TrainingSession;

import java.util.*;


public class TimeTable {


    private Map<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> timetable = new HashMap<>();

    public String addNewTrainingSession(TrainingSession trainingSession) {
        if (trainingSession == null) {
            return "Сессия не может быть пустой, введите пожалуйста сессию, попытайтесь еще раз";
        } else {
            TreeMap<TimeOfDay, List<TrainingSession>> daySchedule = timetable.getOrDefault(trainingSession.getDayOfWeek(), new TreeMap<>());
            List<TrainingSession> listOfTrainByHour = daySchedule.getOrDefault(trainingSession.getTimeOfDay(), new ArrayList<>());
            if (listOfTrainByHour.contains(trainingSession)) {
                return "Точно такая же тренировка на это время уже добавлена";
            }
            listOfTrainByHour.add(trainingSession);
            daySchedule.put(trainingSession.getTimeOfDay(), listOfTrainByHour);
            timetable.put(trainingSession.getDayOfWeek(), daySchedule);
            return "Сессия успешно добавлена";
            //сохраняем занятие в расписании
        }
    }

    public TreeMap<TimeOfDay, List<TrainingSession>> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        if (timetable.containsKey(dayOfWeek)) {
            System.out.println("Тренировки за день недели :" + dayOfWeek);
            return timetable.get(dayOfWeek);
        } else {
            System.out.println("Тренировки за " + dayOfWeek + " еще не были добавлены.");
            return new TreeMap<>();

        }
        //как реализовать, тоже непонятно, но сложность должна быть О(1)
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        TreeMap<TimeOfDay, List<TrainingSession>> daySchedule = timetable.get(dayOfWeek);
        if (daySchedule == null) {
            System.out.println("Тренировки на " + dayOfWeek + " еще не добавлены.");
            return new ArrayList<>();
        }
        List<TrainingSession> sessions = daySchedule.getOrDefault(timeOfDay, new ArrayList<>());
        if (sessions.isEmpty()) {
            System.out.println("Тренировки за " + dayOfWeek + " на время " + timeOfDay + " еще не добавлены.");
        }
        return sessions;
        //как реализовать, тоже непонятно, но сложность должна быть О(1)
    }

    public List<CounterOfTrainings> getCountByCoaches() {
        Map<Coach, Integer> countByCoaches = new HashMap<>();
        if (timetable.isEmpty()) {
            return new ArrayList<>();
        } else {
            for (DayOfWeek day : timetable.keySet()) {
                TreeMap<TimeOfDay, List<TrainingSession>> sessions = timetable.get(day);
                for (TimeOfDay time : sessions.keySet()) {
                    List<TrainingSession> trainingSessions = sessions.get(time);
                    for (TrainingSession training : trainingSessions) {
                        Coach coach = training.getCoach();
                        countByCoaches.put(coach, (countByCoaches.getOrDefault(coach, 0) + 1));
                    }
                }
            }
            Comparator<CounterOfTrainings> comparator1 = (o1, o2) -> Integer.compare(o2.getCountOfTrainings(), o1.getCountOfTrainings());
            List<CounterOfTrainings> counterOfTrainings = new ArrayList<>();
            for (Map.Entry<Coach, Integer> entry : countByCoaches.entrySet()) {
                counterOfTrainings.add(new CounterOfTrainings(entry.getKey(), entry.getValue()));
            }
            counterOfTrainings.sort(comparator1);
            return counterOfTrainings;
        }
    }
}
