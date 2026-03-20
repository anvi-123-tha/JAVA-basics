public class capital{
  public static void main(String args[]){
    String a="aNvithA";
     for(int i=0;i<a.length();i++){
    System.out.print(Character.toUpperCase(a.charAt(i)));}
    System.out.print(" ");
    for(int j=0;j<a.length();j++){
      System.out.print(Character.toLowerCase(a.charAt(j)));
    }
  }
}