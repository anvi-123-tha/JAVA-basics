// class calc{
//     public  calc(){
//       System.out.println("object created");
    
//   }
//   public int add(int n1,int n2){
//     return n1+n2;}
  
// }
// public class anonymousobj {
//   public static void main(String a[]){
//    int n1=2;
//    int n2=4;
//   calc obj=new calc();
//     calc obj1=new calc();
//    int result1=obj.add(n1, n2);
//     int result2=obj1.add(n1, n2);
//    System.out.println(result1);
//       System.out.println(result2);
// }}
class calc{
    public  calc(){
      System.out.println("object created");
    
  }
  public int add(int n1,int n2){
    return n1+n2;}
  
}
public class anonymousobj {
  public static void main(String a[]){
   int n1=2;
   int n2=4;
  new calc();
  int result=new calc().add(n1, n2);
  int result2=new calc().add(n1, n2);
  System.out.println(result);
    System.out.println(result2);
 
}}
