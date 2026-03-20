@FunctionalInterface
interface A{
 void odd();

};


public class lambdatech {
  public static void main(String[] args) { int n=22;
      A obj=()->
      {
        if(n%2==0){
          System.out.println("even");
        }
        else{
          System.out.println("odd");
        }
         
      };
      obj.odd();
  }
}
