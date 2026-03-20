import java.util.Scanner;
class penshop{
  public String  penname(String name){
         if(name.equals("butterflow")){
          return "10";
         }
         else if(name.equals("bright")){
          return "5";
         }
         else if(name.equals("XO")){
          return "20";
         }
         else{
          return "pen not available";
         }
  }
}
public class penstall {
   public static void main(String a[]){
    System.out.println("available pens");
    System.out.println("butterflow");
        System.out.println("XO");
            System.out.println("bright");
             System.out.println(" ");
             for(int i=0;i<=3;i++){
              System.out.println("enter pen name:");
            Scanner scanner=new Scanner(System.in);
           String name=scanner.next();
    penshop pen_name=new penshop();
  String  cost=pen_name.penname(name);
   System.out.println(cost);
             }
         

  }
}
