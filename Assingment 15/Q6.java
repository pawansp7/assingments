class A{
  synchronized public void m1(B obj){
    for(int i=0; i<4; i++){
        System.out.println(Thread.currentThread().getName()+" entered m1()");
    }
    obj.x2();
    }
   synchronized public void m2(){
        for(int i=0; i<4; i++){
            System.out.println(Thread.currentThread().getName()+" inside A m2()");
        }
    }
}
class B{
    synchronized public void x1(A obj){
        for(int i=0; i<4; i++){
            System.out.println(Thread.currentThread().getName()+" entered B x1()");
        }
        obj.m2();
    }
    synchronized public void x2(){
        for(int i=0; i<4; i++){
            System.out.println(Thread.currentThread().getName()+" inside x2()");
        }
    }
}
class First extends Thread{
    A aobj;
    B bobj;
    public First(A a, B b){
        this.aobj = a;
        this.bobj = b;
    }
    public void run(){
        aobj.m1(bobj);
    }
}
class Second extends Thread{
    A aobj;
    B bobj;
    public Second(A a, B b){
        this.aobj = a;
        this.bobj = b;
    }
    public void run(){
        bobj.x1(aobj);
    }
}
class Test{
    public static void main(String... args){
        A a = new A();
        B b = new B();

        Task task = new Task();

        First fir = new First(a,b);
        Second sec = new Second(a,b);

        fir.start();
        sec.start();
    }
}