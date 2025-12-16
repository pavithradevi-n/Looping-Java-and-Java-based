import java.util.*;
class UpperToLower {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);
        ch = (char)(ch + 32);
        System.out.println(ch);
    }
}
