public  class multiplecatch{
  public static void main(String[] args) {
    String s="len";
    int i=0;
    int num[]=new int[5];

      // int i=2;
      // int num[]={1,2,3,4,5};

      // String s="lun";
      // try {
      //   System.out.println(s.length());
      //     int j=8/i;
      //     System.out.println(j);
      //     System.out.println(num[0]);
      //      }//if the statement is correct it executes its value and checks next statement if all statements are correct
      // then it executes its values and finally bye it wont execute catch block
      // if statement is not correct it wont executes it comes out of try and executes its catch block then bye
      try{
        System.out.println(s.length());
        int j=8/i;
        System.out.println(num[5]);
        
      }
            catch (ArithmeticException e) {
        System.out.println("cannot divide");
      }
      catch(ArrayIndexOutOfBoundsException e){
        System.out.println("out of size");
      }
      catch(Exception e){//used to handle all exception when we dont know which type exception to specify
        System.out.println("cannot find length for null");
      }
      System.out.println("bye");
  }
}