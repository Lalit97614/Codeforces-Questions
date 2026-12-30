import java.util.*;
public class A_Game_With_Integer {
  public static void main(String[] args){
    Scanner ob =new Scanner(System.in);
     int t = ob.nextInt();
     while(t-->0){
        int n = ob.nextInt();
        if(n%3==0){
            System.out.println("Second");
        }
        else {
            System.out.println("First");
        }
     }
  }  
}
