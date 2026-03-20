  class A{
  public void show() throws ClassNotFoundException{
    Class.forName("otherclass");
  }
}

public class duckex {


  public static void main(String a[]){
    A obj=new A();
    try {
        obj.show();
    }
     catch (ClassNotFoundException e) {
  System.out.println("no other class"+e); // e is to give classnotfoundexception:otherclass with no other class in output
    }
  }

}
