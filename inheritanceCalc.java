
class Calc{
  public int add(int n1,int n2){
    return n1+n2;}
  public int sub(int n1,int n2){
    return n2-n1;}
}
class AdCalc extends Calc{
  public int mul(int n3,int n4){
    return n3*n4;}
  public int div(int n3,int n4){
    return n4/n3;};
      public int add(int n3,int n4){
    return n3+n4;}
}
class VeryAdCalc extends AdCalc{
   public int pow(int n1,int n2){
    return(int)(Math.pow(n2,n1));
   }
}







public class inheritanceCalc {
  public static void main(String a[]){
 VeryAdCalc obj=new VeryAdCalc();
 int r1=obj.add(1,2);//here it had taken value from Adcalc but Calc parent also has same
//  add method so here if we inherit addmethod from anyone class among these it works but here we 
//have confusion to go with which class whether Adcalc or Calc so this is ambiguity problem so if
//  we try to inherit from both Adcalc and Calc it doesnt work as java doesnot support multiple  inheritance
  int r2=obj.sub(1,2);
   int r3=obj.mul(1,2);
    int r4=obj.div(1,2);
     int r5=obj.pow(1,2);
System.out.println(r1+" "+r2+" "+r3+" "+r4+" "+r5);
  }
}
