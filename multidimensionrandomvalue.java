public class multidimensionrandomvalue {
  public static void main(String a[]){
    int arr[][]=new int[2][2];
    for(int i=0;i<=1;i++){
      for(int j=0;j<=1;j++){
        arr[i][j]=(int)(Math.random()*10); //for single digit random number
            //  arr[i][j]=(int)(Math.random()*100); for double digit random number
        System.out.print(arr[i][j]+" ");
      }
      System.out.println();
    }
  }
}
