enum Day{
  MONDAY,TUESDAY,WEDNESDAY,THURSDAY,FRIDAY,SATURDAY,SUNDAY;
}

public class enumlearn{
  public static void main(String a[]){
          Day s=Day.MONDAY;
          System.out.println(s.ordinal());
          Day[] sarr=s.values();
          for(int i=0;i<7;i++){
            System.out.println(sarr[i]+" "+sarr[i].ordinal());
          }
  }
}