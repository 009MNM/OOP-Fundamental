public class Grade {
    private Student student;
    private Course course;
    private double score;
    private String letterGrade;

    //Constructor
    public Grade(Student student, Course course, double score) {
        this.student = student;
        this.course = course;
        this.score = score;
    }

    //Methods
    public void calculateLetterGrade(){

    }

    public double getGradePoint(){

        return 0;
    }

    public void displayGrade(){
        System.out.println("============================================");
        System.out.println("DAFTAR NILAI MAHASISWA");
        System.out.println("============================================");
        System.out.println("Mahasiswa : " + this.student);
        System.out.println("Mata Kuliah: " + this.course);
        System.out.println("Nilai : " + this.score | "Grade: " + score | " Status: " +  );

    }

    public boolean isPassing(){

        return false;
    }
}
