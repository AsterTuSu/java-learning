package week04.day1221.TreeTest;

import java.util.Objects;

public class Student implements Comparable<Student>{
    private String name;
    private int totalScore;

    public Student() {
    }

    public Student(String name, int totalScore) {
        this.name = name;
        this.totalScore = totalScore;
    }

    /**
     * 获取
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取
     * @return totalScore
     */
    public int getTotalScore() {
        return totalScore;
    }

    /**
     * 设置
     * @param totalScore
     */
    public void setTotalScore(int totalScore) {
        this.totalScore = totalScore;
    }

    public String toString() {
        return "Student{name = " + name + ", totalScore = " + totalScore + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return totalScore == student.totalScore && Objects.equals(name, student.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, totalScore);
    }

    @Override
    public int compareTo(Student o) {
        int max=o.totalScore-this.totalScore;
        if (max!=0){

            return max;
        }

        return this.name.compareTo(o.name);
    }
}
