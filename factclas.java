class factorial{
  public int data(int num){
    int fact=1;
    for(int i=1;i<=num;i++){
      fact=fact*i;
    }
    return fact;
  }
}
public class factclas {
public static void main(){
  int num=5;
  factorial fact=new factorial();
  int result=fact.data(num);
  System.out.println(result);
}
}
