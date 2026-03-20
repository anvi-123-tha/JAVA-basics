abstract class mahindra{
  public abstract void XUV();
}



public class abstractanonymousinner {
  public static void main(String a[]){
     mahindra obj=new mahindra() 
     {
       @Override
       public void  XUV(){
        System.out.println("XUV luxury");
       }
     };
   obj.XUV();
  }
}
