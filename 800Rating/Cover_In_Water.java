



import java.util.*;
public class Cover_In_Water {
    public static void main(String[] args) {
        Scanner ob = new Scanner(System.in);
        int t = ob.nextInt();
        while(t-->0){
            int n = ob.nextInt();
            String s = ob.next();
            int count =0;
            int sum =0;
            int max =0;
            char ch ='.';
            for(int i =0;i<n;i++){
                if(s.charAt(i)==ch){
                    sum++;
                    count++;
                    max = Math.max(max,count);
                }
                else {
                    count =0;
                }
            }
            max = Math.max(max,count);
            if(max>=3){
                System.out.println(2);
            }
            else {
                System.out.println(sum);
            }
        }
    }
}
