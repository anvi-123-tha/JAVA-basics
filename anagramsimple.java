public class anagramsimple{
  public static void    main(String ar[]){
    String a="listen";
    String b="silent";
    a=a.toLowerCase();
    b=b.toLowerCase();
    int count[]=new int[26];
    if(a.length()!=b.length()){
      System.out.println("not anagram");
      return;
    }
    for(int i=0;i<a.length();i++){
      count[a.charAt(i)-'a']++;
         count[b.charAt(i)-'a']--;
    }
    for(int i=0;i<26;i++){
      if(count[i]!=0){
      System.out.println("not anagram");
      return;
    }
  }
  System.out.println("anagram");

  }
}