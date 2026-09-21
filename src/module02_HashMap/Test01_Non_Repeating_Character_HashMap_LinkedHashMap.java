package module02_HashMap;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Test01_Non_Repeating_Character_HashMap_LinkedHashMap {

    static void main() {

        String str = "leetcode";

        Map<Character,Integer> map = new LinkedHashMap<>();

        for(int i = 0; i < str.length(); i++){
            char c = str.charAt(i);
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for(Map.Entry<Character,Integer> entry:map.entrySet()){

            if(entry.getValue() == 1){
                System.out.println(entry.getKey());
                break;
            }

        }
    }
}
