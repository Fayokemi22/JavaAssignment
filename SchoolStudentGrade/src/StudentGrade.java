public class StudentGrade {

    private String[] studentNames;
    private int[][] grades;

    public void setNumberOfStudentWithSubject(int totalStudents, int totalSubjects) {
        this.studentNames = new String[totalStudents];
        this.grades = new int[totalStudents][totalSubjects];
    }

    public void setGrade(int studentIndex, int subjectIndex, int score) {
        this.grades[studentIndex][subjectIndex] = score;
    }

    public int getGrade(int studentIndex, int subjectIndex) {

        return this.grades[studentIndex][subjectIndex];
    }

    public void setStudentName(int index, String name) {

        this.studentNames[index] = name;
    }

    public String getStudentName(int index) {

        return this.studentNames[index];
    }
}
