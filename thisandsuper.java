class A{
  public void call(){
    System.out.print("hello i am anu");
  }
}
class B extends A{
  public void response(){
    System.out.println("hi i am laksh");
  }

  public void pick(){
  this.response();//calling response method of current class i.e B
   super.call();//calling call method of super class i.e A
   
  }
    
}
public class thisandsuper {
  public static void main(String a[]){
   
    B obj=new B();
    obj.pick();

  }
}
