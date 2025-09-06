import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamExample{
    public static void main(String[] args) {
        List <Integer> nums=Arrays.asList(2,4,5,7,6,8);
        
        Stream<Integer> s1=nums.stream();
        Stream<Integer> s2=s1.filter(n->n%2==0);
        Stream<Integer> s3=s2.map(n->n*2);
        int result =s3.reduce(0,(c,e)->c+e);
        
        System.out.println(result);
        // stream cannot be reused
       // s1.forEach(n->System.out.println(n));
       // s2.forEach(n->System.out.println(n));
        //s3.forEach(n->System.out.println(n));
        
        //another method
        int result1=nums.stream()
                        .filter(n->n%2==0)
                        .map(n->n*2)
                        .reduce(0,(c,e)->c+e);
        System.out.println(result1);

    }
    
}