package stack;

public class Runner {
    public static void main(String[] args) {
        // Stack nums=new Stack();
        // nums.push(15);
        // nums.show();
        // nums.push(18);
        // nums.show();
        // nums.push(10);
        // nums.show();
    
        // System.out.println(nums.pop());
        // System.out.println(nums.pop());
        // System.out.println(nums.pop());
        // System.out.println(nums.size());
        // System.out.println(nums.pop());


        // System.out.println("size is "+nums.size());

        Dstack nums=new Dstack();
        nums.push(15);
        nums.show();
        nums.push(18);
        nums.show();
        nums.push(10);
        nums.show();
        nums.push(10);
        nums.show();nums.push(10);
        nums.show();

        nums.pop();
        nums.show();
        nums.pop();
        nums.show();
        nums.pop();
        nums.show();
        nums.pop();
        nums.show();
    }
}
