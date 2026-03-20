interface A{int age=20;
   void show();
   void config();
  //  void age();
}
class B implements A{
  public void show(){
    System.out.println("in show");
  }
  public void config(){
    System.out.println("in config");
  }
  // int age=10;
  // public void age(){
  //   System.out.println("age is:"+age); if age=10 is given then compiler looks for closest defination of age of class B
  // to call age method
  // }
}
public class Interfacelearn {
  public static void main(String a[]){
           A obj=new B();
           obj.show();
           obj.config();
     // A.age=10 cannot assign value to variables of interface as its static and final
         System.out.println("age is:"+A.age);
  }
  
}
