package MiniTest;

public class Student {
    private String id;
    private String name;
    private int age;
    private String gender;
    private double math, physics, chemistry;
    private double avgScore;
    private String rank;

    public Student(String id, String name, int age, String gender, double math, double physics, double chemistry) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.math = math;
        this.physics = physics;
        this.chemistry = chemistry;
        calculateAvgAndRank(); // Tự động tính khi tạo
    }

    public void calculateAvgAndRank() {
        this.avgScore = (math + physics + chemistry) / 3;
        if (avgScore >= 8.0 && math >= 6.5 && physics >= 6.5 && chemistry >= 6.5) this.rank = "Giỏi";
        else if (avgScore >= 6.5 && math >= 5.0 && physics >= 5.0 && chemistry >= 5.0) this.rank = "Khá";
        else if (avgScore >= 5.0 && math >= 3.5 && physics >= 3.5 && chemistry >= 3.5) this.rank = "Trung bình";
        else this.rank = "Yếu";
    }

    // Getter và Setter
    public String getId() { return id; }
    public String getName() { return name; }
    public double getAvgScore() { return avgScore; }
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setScores(double m, double p, double c) { this.math = m; this.physics = p; this.chemistry = c; calculateAvgAndRank(); }

    public void displayRow() {
        System.out.printf("| %-7s | %-18s | %-4d | %-8s | %-7.2f | %-10s |\n",
                id, name, age, gender, avgScore, rank);
    }
}
