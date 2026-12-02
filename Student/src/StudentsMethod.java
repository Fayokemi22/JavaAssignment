public class StudentsMethod {
    private String name;
    private int grade;
    private int score=100;

    public StudentsMethod() {
        this.grade = grade;
        this.score = 100;
        this.name = name;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public int getGrade() {

        return grade;
    }
    public void setGrade(int grade) {
        this.grade = grade;
    }

    public int getScore() {
        return score;
    }

public String introduce(){
     return "Student name: "+getName()+"\n"+"Student Grade : "+getGrade();

}
 public String promote(){
     return "Student Grade has been increased "+ grade +1;
 }

 public boolean hasPassed(int score){
    if(score <  getScore()){
        return false;
    }
    return true;
 }

public boolean isGraduating(){
    if(getGrade()>=12){
        return true;
    }
    return false;
}

}