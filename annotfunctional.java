
@FunctionalInterface
interface A{
  void show();
}
class B implements A{
  @Override
  public void show(){
    System.out.println("in show");
  }
}


public class annotfunctional {
  public static void main(String[] args) {
      A obj=new B();
      obj.show();
  }
}
