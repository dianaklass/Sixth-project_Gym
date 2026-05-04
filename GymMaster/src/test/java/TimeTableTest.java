import org.example.enums.Age;
import org.example.enums.DayOfWeek;
import org.example.model.Coach;
import org.example.model.Group;
import org.example.model.TimeOfDay;
import org.example.model.TrainingSession;
import org.example.services.CounterOfTrainings;
import org.junit.jupiter.api.Test;
import org.example.services.TimeTable;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;

import java.util.*;

public class TimeTableTest {
    private Group gymnasticForAdult;
    private Group gymnasticForChild;
    private Group pilates;
    private Coach coach1;
    private Coach coach2;
    private TimeOfDay timeOfDay1;
    private TimeOfDay timeOfDay2;
    private TimeTable timeTable;

    @BeforeEach
    void setUp() {
        gymnasticForAdult = new Group("Гимнастика", Age.ADULT, 34);
        gymnasticForChild = new Group("Гимнастика", Age.CHILD, 25);
        pilates = new Group("Пилатес", Age.ADULT, 55);
        coach1 = new Coach("Вавилова", "Наталья", "Олеговна");
        coach2 = new Coach("Асемова", "Альбина", "Ренатова");
        timeOfDay1 = new TimeOfDay(13, 45);
        timeOfDay2 = new TimeOfDay(12, 34);

        timeTable = new TimeTable();
    }

    @Test
    void testAddNewTrainingSessionIf2groupsAnd1Coach() {
        TrainingSession firstTraining = new TrainingSession(gymnasticForAdult, coach1, DayOfWeek.MONDAY, timeOfDay1);
        TrainingSession secondTraining = new TrainingSession(gymnasticForChild, coach1, DayOfWeek.FRIDAY, timeOfDay2);
        String result1 = timeTable.addNewTrainingSession(firstTraining);
        String result2 = timeTable.addNewTrainingSession(secondTraining);
        assertEquals("Сессия успешно добавлена", result1);
        assertEquals("Сессия успешно добавлена", result2);

    }

    @Test
    void testAddNewTrainingSessionIfSessionIsNull() {
        TrainingSession trainingSession = null;
        String result = timeTable.addNewTrainingSession(trainingSession);
        assertEquals("Сессия не может быть пустой, введите пожалуйста сессию, попытайтесь еще раз", result);

    }

    @Test
    void testAddTrainingSessionsAtTheSameTime() {
        TrainingSession firstTraining = new TrainingSession(gymnasticForAdult, coach1, DayOfWeek.MONDAY, timeOfDay1);
        TrainingSession secondTraining = new TrainingSession(gymnasticForChild, coach1, DayOfWeek.MONDAY, timeOfDay1);
        String result = timeTable.addNewTrainingSession(firstTraining);
        assertEquals("Сессия успешно добавлена", result);
        result = timeTable.addNewTrainingSession(secondTraining);
        assertEquals("Сессия успешно добавлена", result);
    }

    @Test
    void testAddTrainingSeccionsThenDublicate() {
        TrainingSession firstTraining = new TrainingSession(gymnasticForAdult, coach1, DayOfWeek.MONDAY, timeOfDay1);
        String result = timeTable.addNewTrainingSession(firstTraining);
        assertEquals("Сессия успешно добавлена", result);
        result = timeTable.addNewTrainingSession(firstTraining);
        assertEquals("Точно такая же тренировка на это время уже добавлена", result);
    }

    @Test
    public void getTrainingSessionsForDayIfSameDay() {
        TrainingSession firstTraining = new TrainingSession(gymnasticForAdult, coach1, DayOfWeek.MONDAY, timeOfDay1);
        TrainingSession secondTraining = new TrainingSession(gymnasticForChild, coach1, DayOfWeek.MONDAY, timeOfDay2);
        timeTable.addNewTrainingSession(firstTraining);
        timeTable.addNewTrainingSession(secondTraining);
        TreeMap<TimeOfDay, List<TrainingSession>> treeMap = timeTable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        int total = 0;
        for (List<TrainingSession> list : treeMap.values()) {
            total += list.size();
        }
        assertEquals(2, total);
        Iterator<TimeOfDay> iterator = treeMap.keySet().iterator();
        TimeOfDay key1 = iterator.next();
        TimeOfDay key2 = iterator.next();
        assertTrue(key1.compareTo(key2) < 0);


    }

    @Test
    public void getTrainingSessionForDayIfNotExist() {
        TreeMap<TimeOfDay, List<TrainingSession>> treeMap = timeTable.getTrainingSessionsForDay(DayOfWeek.FRIDAY);
        int total = 0;
        for (List<TrainingSession> list : treeMap.values()) {
            total += list.size();

        }
        assertEquals(0, total);
    }

    @Test
    public void getTrainingSessionForDayIfDifferentDays() {
        TrainingSession firstTraining = new TrainingSession(gymnasticForAdult, coach1, DayOfWeek.MONDAY, timeOfDay1);
        timeTable.addNewTrainingSession(firstTraining);
        TrainingSession secondTraining = new TrainingSession(gymnasticForChild, coach1, DayOfWeek.FRIDAY, timeOfDay2);
        timeTable.addNewTrainingSession(secondTraining);
        TreeMap<TimeOfDay, List<TrainingSession>> treeMap = timeTable.getTrainingSessionsForDay(DayOfWeek.FRIDAY);
        int total = 0;
        for (List<TrainingSession> list : treeMap.values()) {
            total += list.size();
        }
        assertEquals(1, total);
        Iterator<TimeOfDay> iterator = treeMap.keySet().iterator();
        TimeOfDay key1 = iterator.next();
        TimeOfDay key2 = iterator.next();
        assertTrue(key1.compareTo(key2) < 0);

    }

    @Test
    public void getTrainingSessionForDayAndTimeIfTheSameTime() {
        TrainingSession firstTraining = new TrainingSession(gymnasticForAdult, coach1, DayOfWeek.MONDAY, timeOfDay1);
        timeTable.addNewTrainingSession(firstTraining);
        TrainingSession secondTraining = new TrainingSession(gymnasticForChild, coach1, DayOfWeek.MONDAY, timeOfDay1);
        timeTable.addNewTrainingSession(secondTraining);
        List<TrainingSession> list = timeTable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, timeOfDay1);
        assertEquals(2, list.size());

    }

    @Test
    public void getTrainingSessionsForDayAndTimeIfUncorrectDay() {
        TrainingSession firstTraining = new TrainingSession(gymnasticForAdult, coach1, DayOfWeek.MONDAY, timeOfDay1);
        timeTable.addNewTrainingSession(firstTraining);
        List<TrainingSession> list = timeTable.getTrainingSessionsForDayAndTime(DayOfWeek.SATURDAY, timeOfDay1);
        assertEquals(0, list.size());

    }

    @Test
    public void getTrainingSessionsForDayAndTimeIfUncorrectTime() {
        TrainingSession firstTraining = new TrainingSession(gymnasticForAdult, coach1, DayOfWeek.MONDAY, timeOfDay1);
        timeTable.addNewTrainingSession(firstTraining);
        List<TrainingSession> list = timeTable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, timeOfDay2);
        assertEquals(0, list.size());
    }

    @Test
    public void getCountByCoaches() {
        TrainingSession firstTraining = new TrainingSession(gymnasticForAdult, coach1, DayOfWeek.SATURDAY, timeOfDay1);
        TrainingSession secondTraining = new TrainingSession(gymnasticForChild, coach1, DayOfWeek.TUESDAY, timeOfDay1);
        TrainingSession thirdSession = new TrainingSession(pilates, coach2, DayOfWeek.SUNDAY, timeOfDay2);
        timeTable.addNewTrainingSession(firstTraining);
        timeTable.addNewTrainingSession(secondTraining);
        timeTable.addNewTrainingSession(thirdSession);
        List<CounterOfTrainings> list = timeTable.getCountByCoaches();
        assertEquals(coach1, list.get(0).getCoach());
        assertEquals(2, list.get(0).getCountOfTrainings());
        assertEquals(coach2, list.get(1).getCoach());
        assertEquals(1, list.get(1).getCountOfTrainings());
    }

    @Test
    public void getCountByCoachesIfOnlyOne() {
        TrainingSession firstTraining = new TrainingSession(gymnasticForAdult, coach1, DayOfWeek.SATURDAY, timeOfDay1);
        TrainingSession secondTraining = new TrainingSession(gymnasticForChild, coach1, DayOfWeek.TUESDAY, timeOfDay1);
        timeTable.addNewTrainingSession(firstTraining);
        timeTable.addNewTrainingSession(secondTraining);
        List<CounterOfTrainings> list = timeTable.getCountByCoaches();
        assertEquals(1, list.size());

    }

    @Test
    public void getCountByCoachesIfTimeTableIsEmpty() {
        List<CounterOfTrainings> list = timeTable.getCountByCoaches();
        assertEquals(0, list.size());
    }

}
