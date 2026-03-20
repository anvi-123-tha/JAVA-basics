class emp{
  String empname="rakesh";
  int empusn=4343;
  public void name(){
    System.out.println("employeename"+":"+empname+ "\nemployeeusn"+":"+empusn);
  }
}

public class employee {
  public static void main (String a[]){
    emp obj=new emp();
    obj.name();
    
  }
}
