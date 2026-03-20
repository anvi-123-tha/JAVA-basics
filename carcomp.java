import java.util.Scanner;
class carbrands{
  public String cardetails(String carname){
      if(carname.equals("BENZ")){
        return "Speed:600/hr\ncost:50L";
      }
      else if(carname.equals("BMW")){
        return "Speed:500/hr\ncost:40L";
      }
      else if(carname.equals("PORSH")){
        return "Speed:900/hr\ncost:1cr";
      }
      else{
        return "Cars not found";
      }
  }
}
public class carcomp {
  public static void main(String a[]){
     System.out.println("available cars:BENZ,BMW,PORSH");
     System.out.println("Enter car u want:");
     Scanner scanner=new Scanner(System.in);
    String carname=scanner.nextLine();
    scanner.close();
    carbrands cars=new carbrands();
    String car=cars.cardetails(carname);
    System.out.println(car);
  }
}
