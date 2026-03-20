import java.util.Scanner;
abstract class Phonecmp{
  public abstract void sim();
  public void mainfeature(){
    System.out.println("audio call...");
    System.out.println("video call...");
    System.out.println("Music");
    System.out.println("Camera");
    

    }
 
    

}
class customer extends Phonecmp{
  @Override
 
  public void sim(){
    System.out.print("Enter simcard: ");
    Scanner scanner=new Scanner(System.in);
    String ConfirmedSimcard=scanner.nextLine();
    System.out.println("Confirmed Simcard by customer");
    System.out.println(ConfirmedSimcard);
  
  }
 
}
// import java.util.Scanner;
// abstract class Phonecmp{
//   public abstract void sim();
//   public void mainfeature(){
//     System.out.println("audio call...");
//     System.out.println("video call...");
//     System.out.println("Music");
//     System.out.println("Camera");
    

//     }
//     abstract class car{
//       public void feature();
//     }
    

// }
// class customer extends Phonecmp,car{ here inheritance from multiple class is not allowed
//   @Override
//   public void sim(){
//     System.out.print("Enter simcard: ");
//     Scanner scanner=new Scanner(System.in);
//     String ConfirmedSimcard=scanner.nextLine();
//     System.out.println("Confirmed Simcard by customer");
//     System.out.println(ConfirmedSimcard);
  
//   }
//   public void feature(){
//     System.out.println("super");
//   }
// }


public class abstractclass {
  public static void main(String a[]){
      Phonecmp obj=new customer() ;//can create reference of abstracttclass but cannot create object of abstractclass
      obj.sim();
      obj.mainfeature();

  }
}
