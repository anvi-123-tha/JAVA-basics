class mobile{
  public void samsung(){
    System.out.println("not foldable");
  }
}

public class AnonymousInner {
  public static void main(String[] args) {
      mobile obj=new mobile()
  { //Anonymous inner class 
    @Override
    public void samsung(){
      System.out.println("foldable");
    }
  };
      obj.samsung();
  }
}
