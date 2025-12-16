import java.util.*;
class BinaryToDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), dec = 0, base = 1;

        while (n > 0) {
            dec += (n % 10) * base;
            base *= 2;
            n /= 10;
        }
        System.out.println(dec);
    }
}

