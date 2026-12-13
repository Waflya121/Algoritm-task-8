import java.util.Scanner;

class RabinKarpMatcher {
    private static final int BASE = 31;
    private static final int MOD = 1000000007;

    public int countEvenMatches(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();

        if (m > n) return 0;
        if (m == 0) return 0;

        long patternHash = 0;
        long textHash = 0;
        long power = 1;

        for (int i = 0; i < m; i++) {
            patternHash = (patternHash * BASE + (pattern.charAt(i) - 'a' + 1)) % MOD;
            textHash = (textHash * BASE + (text.charAt(i) - 'a' + 1)) % MOD;
            if (i < m - 1) {
                power = (power * BASE) % MOD;
            }
        }

        int count = 0;
      
        for (int i = 0; i <= n - m; i++) {
            if (patternHash == textHash) {
                boolean match = true;
                for (int j = 0; j < m; j++) {
                    if (text.charAt(i + j) != pattern.charAt(j)) {
                        match = false;
                        break;
                    }
                }
                if (match && i % 2 == 0) {
                    count++;
                }
            }

            if (i < n - m) {
                long oldChar = text.charAt(i) - 'a' + 1;
                long newChar = text.charAt(i + m) - 'a' + 1;

                textHash = (textHash - oldChar * power) % MOD;
                if (textHash < 0) textHash += MOD;
                textHash = (textHash * BASE + newChar) % MOD;
            }
        }

        return count;
    }
}

public class SecondTask {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine().trim();
        String pattern = sc.nextLine().trim();

        RabinKarpMatcher matcher = new RabinKarpMatcher();
        System.out.println(matcher.countEvenMatches(text, pattern));

        sc.close();
    }
}
