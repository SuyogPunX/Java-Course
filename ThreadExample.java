/*class A extends Thread{
    public void run(){
        for(int i=1;i<=100;i++){
            System.out.println("Hello");
            try{
                Thread.sleep(10);
            }
            catch(InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}

class B extends Thread{
    public void run(){
        for(int i=1;i<=100;i++){
            System.out.println("world");
            try{
                Thread.sleep(10);
            }
            catch(InterruptedException e){
                e.printStackTrace();
            }
        } 
    }
}


public class ThreadExample {
    public static void main(String[] args) {
        A obj1=new A();
        B obj2=new B();
        obj1.setPriority(Thread.MAX_PRIORITY);
        System.out.println(obj1.getPriority());

        obj1.start();
        try{
            Thread.sleep(2);
        }
        catch(InterruptedException e){
            e.printStackTrace();
        }

        obj2.start();
    }
}
*/



class A implements Runnable{
    public void run(){
        for(int i=1;i<=100;i++){
            System.out.println("Hello");
            try{
                Thread.sleep(10);
            }
            catch(InterruptedException e){
                e.printStackTrace();
            } 
    }
}
}

class B implements Runnable {
    public void run(){
        for(int i=1;i<=100;i++){
            System.out.println("world");
            try{
                Thread.sleep(10);
            }
            catch(InterruptedException e){
                e.printStackTrace();
            }
        } 
    }
}


class count{
    int count;
    public void increment(){
        count++;
    }
}

public class ThreadExample {
    public static void main(String[] args) throws InterruptedException {
        Runnable obj1=new A();
        Runnable obj2=new B();

        Runnable obj3=()->{
            for(int i=1;i<=100;i++){
                System.out.println("Hi");
                try{Thread.sleep(10);}catch(InterruptedException e){e.printStackTrace();}
        }};
        Thread t1=new Thread(obj1);
        Thread t2=new Thread(obj2);
        Thread t3=new Thread(obj3);
        t1.start();
        t2.start();
        t3.start();
        
        count c=new count();
        Runnable c1=()->{
            for(int i=1;i<=100;i++){
                c.increment();
            }
        };

        Runnable c2=()->{
            for(int i=1;i<=100;i++){
                c.increment();
            }
        };

        Thread t4=new Thread(c1);
        Thread t5=new Thread(c2);
        t4.start();
        t5.start();

        t4.join();
        t5.join();
        System.out.println(c.count);
    
    }
}
