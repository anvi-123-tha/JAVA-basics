public class lexicograph{
  public static void main(String args[]){
    String a="welcome";
    String b="java";
    int result=a.compareTo(b);
    System.out.println(result);
    if(result>0){
      System.out.println("b>a");//positive if str1 is after str2
    }
    else{
      System.out.println("a>b");//negative if str1 is before str2
      //if its 0 then both are equal
    }

  }
}