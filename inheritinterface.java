interface A{
  void show();
  void config();
}
interface X{
  void run();
}
interface Y extends X,A{
 
  }

class B implements A,Y {//works in interface
  public void show(){
    System.out.println("in show");
  }
  public void config(){
    System.out.println("in config");
  }
  public void run(){
    System.out.println("run");
  }
}



public class inheritinterface {
  public static void main(String[] args) {
      // A obj=new B();
      // obj.show();
      // obj.config();
      // X obj1=new B(); 
      // obj1.run();
      Y obj=new B();
      obj.show();
      obj.config();
      obj.run();
  }
}
