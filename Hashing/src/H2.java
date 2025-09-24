import java.util.*;
public class H2 {
    public static void main(String[] args) {
        HashMap<String ,Integer> map = new HashMap<>();
        map.put("India",140);
        map.put("USA",40);
        map.put("China",130);
        /*Incrementing values of map*/
        map.put("India",map.get("India")+10);
        System.out.println(map);
        System.out.println(map.get("India"));
        System.out.println(map.get("Japan"));
        System.out.println(map.containsKey("China"));
        map.remove("China");
        System.out.println(map.get("India"));

        for(Map.Entry<String,Integer> e : map.entrySet()){
            System.out.println(e.getKey());
            System.out.println(e.getValue());
        }

        Set<String> keys = map.keySet();
        for(String s : keys){
            System.out.println(s);
        }
        Map.Entry<String,Integer> e = map.entrySet().iterator().next();

    }
}
