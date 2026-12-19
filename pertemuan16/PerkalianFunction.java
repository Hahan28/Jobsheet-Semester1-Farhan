import java.util.Scanner;
public class PerkalianFunction {
    public static void main(String[] args) {
        int nilai1=5, nilai2= 0;
        System.out.println(kaliFunction(nilai1, nilai2));
    }

    static int kaliFunction(int m, int n) {
        if(n==1) {
            return m;
        }else{
            return m + kaliFunction(m, n-1);
        }
    }   
}
