public static void main(String a[]){
  // operators
  int num=4;
  int num1=5;
  int num2=3;
  int num3=4;
  
  System.out.printf("%d+%d=%d%n",num1,num2,num1+num2);
  System.out.printf("%d-%d=%d%n",num1,num2,num1-num2);
  System.out.printf("%d*%d=%d%n",num1,num2,num1*num2);
  System.out.printf("%d/%d=%d%n",num1,num2,num1/num2);//returns quotient(/)
  System.out.printf("%d%%%d=%d%n",num1,num2,num1%num2);//returns remainder(%)
  // if else statements
  if(num1>num2 || num1>num3){
    System.out.printf("%d is greater than %d and %d%n",num1,num2,num3);
  }
  else if(num2>num1 && num2>num3){
    System.out.printf("%d is smaller%n",num2);
  }
  else{
    System.out.printf("all numbers are equal%n");
  }
  //ternary operator
  System.out.println((num%2==0)?"even":"odd");//ternary for if else
  System.out.println((num1>num2||num1>num3)?"num1 is greater than num2 and num3":
  (num2>num1 && num2>num3)?"num2 is smaller":"all are equal");//ternary for if else,elseif

}