class Airoplane{
   String cmp;
   static int launch;

    public Airoplane() {
      cmp="indigo";
      System.out.println(cmp);
    }// constructor is called twice automatically as  object is created twice
   
  static { launch=1998;
     System.out.println(launch);
  }// static block is called once automatically even if two object is created

}


public class staticblock {
  public static void main(String a[]){
     Airoplane obj1=new Airoplane();
        Airoplane obj2=new Airoplane();
        
  }
}
