public class Student {
    private String studName;
    private int studRollNumber;
    private double studMarks;

    public Student(String studName, int studRollNumber, double studMarks) {
        this.studName = studName;
        this.studRollNumber = studRollNumber;
        this.studMarks = studMarks;
    }

    public String getStudName() {
        return studName;
    }

    public int getStudRollNumber() {
        return studRollNumber;
    }

    public double getStudMarks() {
        return studMarks;
    }
}