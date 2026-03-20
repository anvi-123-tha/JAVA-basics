public class fib {
  public static void main(String a[]){
    int n1=0;
    int n2=1;
    int sum=0;
    int n=10;
    System.out.println(n1);
    for(int i=0;i<n;i++){
      sum=n1+n2;
      System.out.println(sum);
      n1=n2;
      n2=sum;


    }
  }
}
