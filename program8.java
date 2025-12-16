import java.util.*;
class DecimalToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), bin = 0, place = 1;

        while (n > 0) {
            bin += (n % 2) * place;
            place *= 10;
            n /= 2;
        }
        System.out.println(bin);
    }
}

