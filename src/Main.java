public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Aruzhan Sadykova", "230101", "Software Engineering");
        Student s2 = new Student("Daniyar Omarov", "230102", "Computer Science");
        Student s3 = new Student("Madina Akhmetova", "230103", "Big Data Analysis");
        Student s4 = new Student("Alikhan Serik", "230104", "Cybersecurity");
        Student s5 = new Student("Dana Nurlanova", "230105", "Software Engineering");
        s1.updateGPA(3.8);
        s1.addCredits(60);
        s2.updateGPA(3.2);
        s2.addCredits(75);
        s3.updateGPA(3.6);
        s3.addCredits(67);
        s4.updateGPA(2.9);
        s4.addCredits(40);
        s5.updateGPA(3.4);
        s5.addCredits(65);

        Student[] students = {s1, s2, s3, s4, s5};

        System.out.println("All students");
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }
        Course course = new Course("Object-Oriented Programming", "A.Aidana", students.length);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }

        System.out.println();
        System.out.println("Course");
        System.out.print(course);
        System.out.println("Average GPA: " + String.format("%.2f", course.courseAverageGPA()));
        System.out.println("Highest credit student: " + course.highestCreditStudent().getName());
        System.out.println("\nArray processing");
        System.out.println("Top student: " + getTopStudent(students).getName());
        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
    }

    static Student getTopStudent(Student[] arr) {
        Student top = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i].getGpa() > top.getGpa()) {
                top = arr[i];
            }
        }
        return top;
    }

    static int countHonors(Student[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].isHonors()) {
                count++;
            }
        }
        return count;
    }

    static int totalCredits(Student[] arr) {
        int total = 0;
        for (int i = 0; i < arr.length; i++) {
            total += arr[i].getCredits();
        }
        return total;
    }
}