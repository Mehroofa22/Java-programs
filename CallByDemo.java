public class CallByDemo{
   static void changeValue(int x){
     x=100;
     System.out.println("inside method (Value):"+x);
 }
   static void changeReference(int[] arr){
     arr[0]=100;
     System.out.println("inside method (Reference):"+arr[0]);
 }
 public static void main(String[] args){
     int num=10;
     System.out.println("before call by value"+num);
     changeValue(num);
     System.out.println("After call by value"+num);
     System.out.println();
     int[] arr={10,20,30};
     System.out.println("before call by Reference"+arr[0]);
     changeReference(arr);
     System.out.println("after call by reference"+arr[0]);
  }
 }


