class A{
  public void show1(){
    System.out.println("in A show");
  }
}
class B extends A{
  public void show2(){
    System.out.println("in B show");
  }
}

public class upcastlearn {
  public static void main(String a[]){
 A obj=(A)new B();//upcasting from child->parent
obj.show1();
B obj1=(B)obj;//downcasting from parent->child
obj1.show2();
  }
}
