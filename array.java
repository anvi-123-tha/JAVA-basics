import java.util.Scanner;
public class array{
public static void main(String a[]){
  int arr[]=new int[5];
  System.out.println("Enter number:");
  Scanner scanner=new Scanner(System.in);
  for(int i=0;i<=4;i++){
    
   arr[i]=scanner.nextInt();

  }
  scanner.close();
  for(int i=0;i<=4;i++){
    System.out.println(arr[i]);
  }
}
}