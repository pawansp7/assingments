interface CertificateProvider{
    void generateCertificate();
    
}
abstract class Course{
    private String title;
    private int duration;

    public Course(String title, int duration){
        this.title = title;
        this.duration = duration;
    }
    abstract void startCourse();
    abstract void endCourse();

    public void courseDetails(){
        System.out.println("Couse name is "+title+ " duration of this course "+duration+ " hours");
    }
    public String getTitle(){
        return title;
    }
}
class VideoCourses extends Course implements CertificateProvider{

    public VideoCourses(String title, int duration){
        super(title, duration);
    }
    public void startCourse(){
        System.out.println("Videot course " + getTitle()+ " has started.");
    }
    public void endCourse(){
        System.out.println("Vidoe couse "+ getTitle()+ " has ended");
    }
    public void generateCertificate(){
        System.out.println("Certificate genrate for video couses "+getTitle());
    }
}
class LiveCourses extends Course{

    public LiveCourses(String title, int duration){
        super(title, duration);
    }
    public void startCourse(){
        System.out.println("Live course " + getTitle()+ " has started.");
    }
    public void endCourse(){
        System.out.println("Live course "+getTitle()+ " has ended");
        
    }
}
class Test{
    public static void main(String[] args) {
        VideoCourses vd = new VideoCourses("Learn java with pawan sir", 48);
        vd.courseDetails();
        vd.startCourse();
        vd.endCourse();
    }
}
