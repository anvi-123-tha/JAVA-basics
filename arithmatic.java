import java.util.Scanner;
class arith{
   int n1;//instance variable
    int n2;
  public void task(){
   
    Scanner scan=new Scanner(System.in);
    System.out.println("enter n1:");
    n1=scan.nextInt();
    System.out.println("enter n2:");
    n2=scan.nextInt();
    scan.close();
  }
}
class addition extends  arith{
  public int add(int n1,int n2){
    return  n1+n2;
  }
}
class substraction extends addition{
  public int sub(int n1,int n2){
    return n1-n2;
  }
}
class multiplication extends substraction{
  public int mul(int n1,int n2){
    return n1*n2;
  }
}
public class arithmatic{
  public static void main(String[] args) {
      multiplication obj=new multiplication();
      obj.task();
      System.out.println(obj.add(obj.n1,obj.n2));//n1 and n2 are instance variable belong to object created from class
      System.out.println(obj.sub(obj.n1,obj.n2));
      System.out.println(obj.mul(obj.n1,obj.n2));

  }
}
