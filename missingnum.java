public class missingnum {
  public static void main(String[] args) {int n=5;
    int arr[]={1,2,3,5};
    int find=n*((n+1)/2);
    int sum=0;
    for(int i=0;i<4;i++){
      sum=sum+arr[i];
;    }
  System.out.println(find-sum);

    
  }
  
}
