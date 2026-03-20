 import java.util.Scanner;

 public class multidimension {
public static void main(String a[]){

 int arr[][]=new int[3][4];//take number of rows as i and couloms as j
 System.out.println("Enter elements:");
 Scanner scanner=new Scanner(System.in);
 for(int i=0;i<=2;i++){
   for(int j=0;j<=3;j++){
   arr[i][j]=scanner.nextInt();
   }
 }
scanner.close();
 System.out.println(" ");
  for(int i=0;i<=2;i++){
     for(int j=0;j<=3;j++){
     System.out.print(arr[i][j]);
     
      System.out.print(" ");
     }
       System.out.println();
    }

  }

}