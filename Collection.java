

import java.util.HashMap;

import java.util.Map;

public class Collection {
    public static void main(String[] args) {
        Map<String,Integer> marks=new HashMap<String,Integer>();
        marks.put("suyog",69);
        marks.put("sijan", 78);
        marks.put("jsd", 76);
        
        for(String key: marks.keySet()){
            System.out.println(key+":"+marks.get(key));
        }

    }

}
