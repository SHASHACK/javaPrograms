package practice;

public class ReverseInteger {

    public static int reverse(int x) {

        int rev = 0; // stores reversed number

        while (x != 0) {

            int digit = x % 10; // get last digit
            x /= 10;            // remove last digit

            // ---- Overflow check ----
            // If rev > MAX/10 → multiplying by 10 will overflow
            // If rev == MAX/10 → digit must be <= 7 (last digit of INT_MAX)
            if (rev > Integer.MAX_VALUE / 10 ||
                    (rev == Integer.MAX_VALUE / 10 && digit > 7))
                return 0;

            // Similar check for negative side
            if (rev < Integer.MIN_VALUE / 10 ||
                    (rev == Integer.MIN_VALUE / 10 && digit < -8))
                return 0;

            rev = rev * 10 + digit; // append digit
        }

        return rev;
    }

    public static void main(String[] args) {
        System.out.println(reverse(-123));  // -321
        System.out.println(reverse(120));   // 21
    }
}