
class Calc{
  public int add(int n1,int n2){
    return n1+n2;
  }
}

class AdCalc extends Calc{
  @Override
  public int add(int n2,int n3){//same method as well as same type of parameter between two classes
    return n2+n3;
  }
}


public class Methodoverride {
   public static void main(String a[]){
   AdCalc obj=new AdCalc();
   int r1=obj.add(1,2);
   System.out.println(r1);
  }
}

