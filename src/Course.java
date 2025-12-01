public class Course {
    private String courseCode;
    private String courseName;
    private int credits;
    private String lecturer;
    private static int totalCourses = 0;

    //Constructors
    public Course(String courseCode, String courseName, int credits, String lecturer) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.credits = credits;
        this.lecturer = lecturer;
    }

    //Methods
    public void displayCourseInfo(){
        System.out.println("============================================");
        System.out.println("DAFTAR MATA KULIAH");
        System.out.println("============================================");
        System.out.println("");


    }
}

