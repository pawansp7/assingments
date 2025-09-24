import java.util.ArrayList;
class Student{
    private String name;
    private Char grade;
    private String courses;

    public Student(String name, char grade, String courses){
        this.name = name;
        this.grade = grade;
        this.courses = courses;
    }

        public String getfullDetails(){
            return name+" "+grade+" "+courses" ";
        }
    }





class Courses{
       private ArrayList<Student> al = new ArrayList<Student>();

        public void addCourses(Student courses){
            al.add(courses);
        }
        public void removeCourses(Student courses){
            al.remove(courses);
        }
        public void display(){
            for(Student courses : al){
                System.out.println(courses.getfullDetails());
            }
        }
}

class Test{
    public static void main(String args[]){
        Student s1 = new Student();
        Courses array[i] = 
    }
}