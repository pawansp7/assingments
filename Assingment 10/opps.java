class Person{
    private String name;
    private int age;


    public Person(int age,String name)
    {
        this.age=age;
        this.name=name;
    }

    public void display()
    {
        System.out.print("age of the person "+this.age);
        System.out.print("name of the person "+this.name);
    }

}

class Time{
    private int hour;
    private int minute;
    private int second;

    public Time(){

    }

    public Time(int hour,int minute,int second)
    {
        this.hour=hour;
        this.minute=minute;
        this.second=second;
    }

    public Time add(Time t1,Time t2){
        Time temp=new Time();
        if(((t1.hour*3600)+(t1.minute*60)+t1.second)+((t2.hour*3600)+(t2.minute*60)+t2.second)>86400)
        {
            
            return temp;
        }

        temp.second=t1.second+t2.second;
        if(temp.second>60)
        {
            temp.minute=temp.minute+(temp.second/60);
            temp.second=temp.second%60;
        }
        temp.minute=temp.minute+t1.minute+t2.minute;
        if(temp.minute>60)
        {
            temp.hour=temp.hour+(temp.minute/60);
            temp.minute=temp.minute%60;
        }
        temp.hour=temp.hour+t1.hour+t2.hour;

        return temp;

        
    }

    public void display()
    {
        System.out.print("hour :"+this.hour+"min:"+this.minute+"sec:"+this.second);

    }
}

class Test{
    public static void main(String args[])
    {
        Time t1=new Time(10,20,30);
        t1.display();
        Time t2=new Time(10,20,41);
        Time result=new Time();
         result=result.add(t1,t2);
         System.out.println();
        result.display();

        
    }
}