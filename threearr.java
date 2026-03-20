import java.util.Scanner;
public class threearr {
  public static void main(String a[]){
    int arr[][][]=new int[3][3][2];
       Scanner scanner=new Scanner(System.in);
       System.out.println("Enter number:");
    for(int i=0;i<arr.length;i++){
      for(int j=0;j<arr[0].length;j++){
        for(int k=0;k<arr[0][0].length;k++){
      
         arr[i][j][k] =scanner.nextInt();
        }
      }
    }
    scanner.close();
     for(int i=0;i<arr.length;i++){
      for(int j=0;j<arr[0].length;j++){
        for(int k=0;k<arr[0][0].length;k++){
      
         System.out.print(arr[i][j][k]+" ");
        }
      }
      System.out.println();
    }
  }
}
