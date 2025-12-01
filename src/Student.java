import.java
public class Student {
    //Attributes
    private String studentId;
    private String name;
    private int enrollmentYear;
    private String major;
    private double gpa;
    private static int totalStudents = 0;

    //Constructors
    public Student() {
        this.studentId = studentId;
        this.name = name;
        this.major = major;
        this.enrollmentYear = enrollmentYear;
        this.gpa = gpa;
        totalStudents++;
    }

    //Methods
    public void displayStudentInfo(){
        System.out.println("============================================");
        System.out.println("DAFTAR MAHASISWA");
        System.out.println("============================================");
        System.out.println(studentId + name);
        System.out.println("Jurusan       : " + major);
        System.out.println("Tahun Masuk   : " + enrollmentYear);
        System.out.println("GPA           : " + gpa);
        System.out.println("Status        : " + );
        System.out.println("Lama Kuliah   : " + enrollmentYear);
        System.out.println("--------------------------------------------");
    }

    public void updateGPA(double newGPA){
        this.gpa = newGPA;
    }

    public String getStudentStatus(){
        return "";
    }

    public int getStudyDuration(){

        return 0;
    }

    static int getTotalStudents(){

        return 0;
    }

}

