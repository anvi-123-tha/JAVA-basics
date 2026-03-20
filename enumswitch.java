enum OrderStatus{
  SUCCESS,FAILURE,PENDING;
}


public class enumswitch {
  public static void main(String a[]){
    OrderStatus s=OrderStatus.PENDING;
    switch(s){
      case SUCCESS:
        System.out.println("ordered successfully");
        break;
           case PENDING:
        System.out.println("payment pending");
        break;
           case FAILURE:
        System.out.println("order failed");
        break;
    }
  
  }
}
