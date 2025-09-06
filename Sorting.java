import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Collections;

public class Sorting {
    public static void main(String[] args) {

        Comparator<String> com=new Comparator <String>(){
            public int compare(String i,String j){
              // return i.compareTo(j);
               return Integer.compare(i.length(),j.length());
            }
        };

        
        List<String>  nums=new ArrayList<>();
        /*nums.add("A");
        nums.add("K");
        nums.add("F");
        nums.add("D"); */

        nums.add("Apple");
        nums.add("Kiwi");
        nums.add("Fig");
        nums.add("Banana");
        Collections.sort(nums,com);
        System.out.println(nums);

    }

    
}