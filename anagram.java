
import java.util.Arrays;

public class anagram{
  public static void main(String[] args) {
      String s1="LISTEN";
      String s2="SILENT";
      if(s1.length()!=s2.length()){
        System.out.println("Not anagram");
      }
      else{
        char st1[]=s1.toLowerCase().toCharArray();
        char st2[]=s2.toLowerCase().toCharArray();
     Arrays.sort(st1);
       Arrays.sort(st2);
      if(Arrays.equals(st1,st2)){
        System.out.println("anagram");
      }
      }
  }
}
