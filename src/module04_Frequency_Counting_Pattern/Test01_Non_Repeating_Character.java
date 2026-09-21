package module04_Frequency_Counting_Pattern;

public class Test01_Non_Repeating_Character {

    static void main() {

        //First count frequncy
       String str ="leetcode";
       int freq[] =new int[256];

       for(int i=0;i<str.length();i++){

         char c = str.charAt(i);
         freq[c]++;
       }


       //Find first non-repeating character
        for(int i=0;i<str.length();i++){

         char c = str.charAt(i);
         if(freq[c]==1){
             System.out.println("First non-repeating character is: "+c);
             break;
         }
       }


    }
}
