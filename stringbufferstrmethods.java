public class stringbufferstrmethods{
  public static void main(String a[]){
    StringBuffer str=new StringBuffer("Anvitha");
    str.append(("lakshya"));
      System.out.println(str);
    System.out.println(   str.delete(0,2));
    System.out.println(   str.reverse());
    System.out.println(str.isEmpty());
    System.out.println(  str.repeat("abc",3));
     System.out.println(str.indexOf("A"));
     System.out.println(str.substring(0,1));
     
  }
}
