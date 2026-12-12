public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;
    public Course(String courseName, String instructor, int size){
        this.courseName=courseName;
        this.instructor=instructor;
        this.students = new Student[size];
    }
    public void addStudent(Student s, int index){
        students[index]=s;
    }
    public double courseAverageGPA(){
        double sum=0;
        int count=0;
        for (int i=0; i<students.length; i++){
            if(students[i]!=null){
                sum+=students[i].getGpa();
                count++;
            }
        }
        if (count==0){
            return 0.0;
        }
        return sum/count;
    }
    public Student highestGPA(){
        Student best= null;
        for (int i=0; i<students.length;i++){
            if(students[i]==null){
                continue;
            }
            if (best==null || students[i].getGpa()>best.getGpa()){
                best=students[i];
            }
        }
        return best;
    }
    public Student highestCreditStudent(){
        Student best= null;
        for (int i=0; i<students.length;i++){
            if(students[i]==null){
                continue;
            }
            if (best==null || students[i].getCredits()>best.getCredits()){
                best=students[i];
            }
        }
        return best;
    }
    @Override
    public String toString(){
        String result = "Course: " + courseName +"\n"+ "Instructor: " + instructor+"\n";
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                result += "  " + (i + 1) + ". " + students[i].getName() + "\n";
            }
        }
        return result;
    }
}