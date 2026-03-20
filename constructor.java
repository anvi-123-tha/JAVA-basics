class human extends Object{
  int age;
  String name;
  public human(){//default constructor
    age=20;
    name="Anvitha";

  }
    public human(int age,String name){//parameterized constructor
this.age=age;
this.name=name;
  }
  

}




public class constructor {
  public static void main(String a[]){
    human obj=new human();
        human obj1=new human(9,"lakshya");
    // System.out.println(obj.age+" "+obj.name);
    //     System.out.println(obj1.age+" "+obj1.name);
  }
}
