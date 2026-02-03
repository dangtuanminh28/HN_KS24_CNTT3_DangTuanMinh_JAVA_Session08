package Test;

class Student {
    private String id;
    private String name;
    private double score;

    public Student(String id, String name, double score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getScore() { return score; }
    public void setScore(double score) { this.score = score; }

    public String getRank() {
        if (this.score >= 8.0) return "Giỏi";
        if (this.score >= 6.5) return "Khá";
        return "Trung Bình";
    }

    public String toString() {
        return String.format("ID: %s | Tên: %-15s | Điểm: %5.1f | Học lực: %s",
                id, name, score, getRank());
    }
}
//