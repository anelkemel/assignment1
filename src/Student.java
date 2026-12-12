public class Student {
    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;
    public Student(String name, String id, String major) {
        this.name = name;
        this.id = id;
        this.major = major;
        this.gpa = 0.0;
        this.credits = 0;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getMajor() {
        return major;
    }
    public void setMajor(String major) {
        this.major = major;
    }
    public double getGpa() {
        return gpa;
    }
    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
    public int getCredits() {
        return credits;
    }
    public void setCredits(int credits) {
        this.credits = credits;
    }
    public void addCredits(int c){
        credits=credits+c;
    }
    public void updateGPA(double newGPA){
        setGpa(newGPA);
    }
    public boolean isHonors(){
        if (gpa>=3.5){
            return true;
        }
        return false;
    }
    @Override
    public String toString(){
        return "Student: " + name + " ID: " + id + " Major: " + major + " GPA: " + String.format("%.2f", gpa) + " Credits: " + credits;
    }

}