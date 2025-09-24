class Student{
    private String name;
    private double mathMarks;
    private double scienceMarks;

    public void SetData(String name, double mathMarks, double scienceMarks){
        this.name = name;
        this.mathMarks = mathMarks;
        this.scienceMarks = scienceMarks;
    }

    public void setA(String name){
        this.name = name;
    }
    public void setB(double mathMarks){
        this.mathMarks = mathMarks;
    }
    public void setC(double scienceMarks){
        this.scienceMarks = scienceMarks;
    }
    public void getAverage(){
        System.out.println("Result " + (mathMarks+scienceMarks) / 2);
        
    }
    public double display(double mathMarks, double scienceMarks){
        return (mathMarks+scienceMarks) / 2;
    }
    
}

class Test{

    public static void main(String args[]){
        Student obj = new Student();
        obj.setA("pawan");
        obj.setB(20);
        obj.setC(30);
        obj.getAverage();

        double result = obj.display(20,20);
        System.out.println(result);
    }
}