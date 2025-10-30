import java.util.Arrays;

public class Student {
    private String name;
    private int[] marks;
    private int total;
    private double average;
    private String grade;

    public Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
        calculate();
    }

    private void calculate() {
        total = 0;
        if (marks != null) {
            for (int m : marks) total += m;
            average = marks.length > 0 ? (double) total / marks.length : 0.0;
        } else {
            average = 0.0;
        }

        if (average >= 90) grade = "A";
        else if (average >= 75) grade = "B";
        else if (average >= 60) grade = "C";
        else grade = "F";
    }

    public String toFileString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Name: ").append(name).append(System.lineSeparator());
        sb.append("Marks: ").append(Arrays.toString(marks)).append(System.lineSeparator());
        sb.append("Total: ").append(total).append(System.lineSeparator());
        sb.append("Average: ").append(String.format("%.2f", average)).append(System.lineSeparator());
        sb.append("Grade: ").append(grade).append(System.lineSeparator());
        sb.append("---------------------------").append(System.lineSeparator());
        return sb.toString();
    }

    // Getters if needed
    public String getName(){ return name; }
    public int[] getMarks(){ return marks; }
    public int getTotal(){ return total; }
    public double getAverage(){ return average; }
    public String getGrade(){ return grade; }
}
