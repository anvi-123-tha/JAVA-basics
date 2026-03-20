class personnel{
   private String name;
  private  int age;//instance variable
    public void  setage(int age){//local variable
    this.age=age;
  }
  public void setname(String b){
    name=b;
  }
  
  public int getage(){
    return age;
  }
  public String getname(){
    return name;
  }

}

public class mydetail {
 public static void main(String a[]){
  personnel obj=new personnel();
  obj.setage(20);
  obj.setname("Anvitha");
  System.out.println(obj.getname()+" "+obj.getage());


 }
}


