import java.util.Scanner;
class evenException extends Exception{
public evenException(String string){
  super(string);
  
}
}
class oddException extends Exception{
  public oddException(String str){
    super(str);
  }
}
public class customexcep {
  public static void main(String a[]){
    Scanner sc=new Scanner(System.in);
    System.out.println("enter i:");
    int i=sc.nextInt();
        System.out.println("enter j:");
   int j=sc.nextInt();

   int result=0;
    try{
      result=i/j;
      if(result%2==0){
        throw new evenException("---------even issue---------");
      }
      else if(result%2!=0){
        throw new oddException("----------odd issue-----------");
      }
    }
    catch(evenException e){
      System.out.println("its even"+" "+e);
    }
    catch(oddException e){
      System.out.println("its odd"+" "+e);
    }
  }
}
