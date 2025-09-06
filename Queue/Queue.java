package Queue;

public class Queue {
    int queue[]=new int[5];
    int size;
    int front;
    int rear;

    public void enQueue(int data){ //adding
        if(!isFull()){
            queue[rear]=data;
            rear=(rear+1)%5;
            size=size+1;
        }
        else{
            System.out.println("Queue is full");
        }
    }

    public int deQueue(){  //not removing shifting values
        int data=queue[front];
        if(!isEmpty()){
            front=(front+1)%5;
            size=size-1; 
        }
        else{
            System.out.println("Queue is empty");
        }
        return data;
    }
    public void show(){
        System.out.print("Elements: ");
        for(int i=0;i<size;i++){
            System.out.print(queue[(front+i)%5]+" ");
        }
        System.out.println();

        for(int q:queue){
            System.out.print(" "+q);
        }

    }

    public int getSize(){
        return size;
    }

    public boolean isEmpty(){
        return getSize()==0;
    }

    public boolean isFull(){
        return getSize()==5;
    }
       
}
