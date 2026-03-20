public class min{
  public static void main(String a[]){
    int arr[]={2,3,4,5};
    int min=arr[0];
    for(int i=0;i<4;i++){
      if(arr[i]<=min){
        min=arr[i];
      }
    }
    System.out.println(min);
  }
}