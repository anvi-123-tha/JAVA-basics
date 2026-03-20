class A{
  public void show(){
    System.out.println("in show");
  }
  class B{
    public void config(){
      System.out.println("in config");
    }
  }
}
public class innerclass {
  public static void main(String[] args) {
        A obj=new A();
  obj.show();
 A.B obj1=obj.new B();//object of B belongs to object of A
 obj1.config();
  }


}
