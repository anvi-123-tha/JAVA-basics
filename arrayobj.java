class Student{
  int rollno;
  String name;
  int marks;
}
public class arrayobj {
  public static void main(String a[]){
 Student s1=new Student();
s1.rollno=1;
s1.name="anvitha";
s1.marks=100;
 Student s2=new Student();
s2.rollno=3;
s2.name="lars";
s2.marks=200;
 Student s3=new Student();
s3.rollno=2;
s3.name="lakshya";
s3.marks=100;
    
Student student[]=new Student[3];
student[0]=s1;
student[1]=s3;
student[2]=s2;

// for(int i=0;i<student.length;i++){
//   System.out.println(student[i].rollno +" "+ student[i].name+" "+student[i].marks);
  
// }
// enhanced for loop
for(Student std:student){
  System.out.println(std.rollno+" "+std.name+" "+std.marks);
}   
  }
}
