package Oracle;

public class Patient {
    String pateintName;
    int[] Schedule;
    int age;
    String choiceDoctor;
    String specialization;

    public Patient(String pateintName, int[] schedule, int age, String choiceDoctor) {
        this.pateintName = pateintName;
        Schedule = schedule;
        this.age = age;
        this.choiceDoctor = choiceDoctor;
    }
}
