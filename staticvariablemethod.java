class laptop{
  static String name;
 static String brand;
 static int cost;
 

  public void  software(){
   System.out.println(name+":"+brand+":"+cost);
  }
  public static void  syst(){
   System.out.println(name+":"+brand+":"+cost);
  }
}
public class staticvariablemethod {
  public static void main(String a[]){
     laptop sys1=new laptop();
     sys1.name="laptop";
     sys1.brand="Samsung";
     sys1.cost=100000;
     laptop sys2=new laptop();
     sys2.name="laptop";
     sys2.brand="DELL";
     sys2.cost=50000;

     sys1.name="software system";//usecase if u want to change same component value
     // of multiple objects then to reduce time use staic variable
     sys1.software();
     sys2.software();


  }
}
