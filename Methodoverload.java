


class Calc{
  public int add(int n1,int n2){
    return n1+n2;
  }
}
class AdCalc extends Calc{
  public int add(int n2,int n3,double n4){//same method but different type of parameters 
    //between two classes
    return (int)(n2+n3+n4);
  }
}
public class Methodoverload {
  
  public static void main(String a[]){
   AdCalc obj=new AdCalc();
   int r1=obj.add(2,3,3.3);
   System.out.println(r1);
  }
}




