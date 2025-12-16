import java.util.*;
class CountBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), zero = 0, one = 0;

        while (n > 0) {
            if (n % 10 == 0) zero++;
            else one++;
            n /= 10;
        }
        System.out.println("0s = " + zero);
        System.out.println("1s = " + one);
    }
}

