class Task{
    synchronized public void m1(){
        for(int i=0; i<3; i++){
        System.out.println(Thread.currentThread().getName()+" - first");}
    }
    synchronized public void m2(){
        for(int i=0; i<3; i++){
        System.out.println(Thread.currentThread().getName()+" - Second");}
    }
    public void m3(){
        for(int i=0; i<3; i++){
        System.out.println(Thread.currentThread().getName()+" - Third");}
    }
}
class MyThread extends Thread{
    Task task;
    public MyThread(Task task, String name){
        this.task = task;
    }
    public void run(){
        task.m2();
        task.m3();
        task.m1();
    }

}
class Test{
    public static void main(String... args){
        Task task = new Task(); 

        MyThread t1 = new MyThread(task, "Thread-1");
        MyThread t2 = new MyThread(task, "Thread-2");
        MyThread t3 = new MyThread(task, "Thread-3");
        
        t2.start();
        t1.start();
        t3.start();
    }
}