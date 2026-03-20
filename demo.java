class calculator{  int num=4;
  public int add(int num1,int num2){
       int result=num1+num2;
       return result;
  }

}
public class demo {
     public static void main(String a[]){ 
  int num1=2;
  int num2=4;  

  calculator addi=new  calculator();
  
  calculator addi1=new  calculator();
  int r=addi.add(num1,num2);
  System.out.println(r);
   addi1.num=5;
  System.out.println(addi.num);
  System.out.println(addi1.num);
}
}

