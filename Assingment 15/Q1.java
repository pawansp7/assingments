class Task{
    synchronized void m1(){
        for(int i=0; i<=5; i++){
            System.out.println(Thread.currentThread().getName()+"java is fun");
        }
    }
  
}
class MyThread extends Thread{
    Task task;
    MyThread(Task task, String name){
        super(name);
        this.task = task;
    }
    public void run(){
        task.m1();
    }
}
class Test {
    public static void main(String args[]){
        Task task = new Task();

        MyThread t1 = new MyThread(task, "Thread-1");
        MyThread t2 = new MyThread(task, "Thread-2");
        t1.start();
        t2.start();  
    }
}