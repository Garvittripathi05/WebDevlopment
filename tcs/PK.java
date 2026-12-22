import java.util.*;

public class PK{

    static char reflect(char ch, char op) {

        if (op == 'M') {
            switch (ch) {
                case 'b': return 'd';
                case 'd': return 'b';
                case 'p': return 'q';
                case 'q': return 'p';
                case 'P': return 'q';

                case 'A':
                case 'H':
                case 'I':
                case 'M':
                case 'O':
                case 'T':
                case 'U':
                case 'V':
                case 'W':
                case 'X':
                case 'Y':
                case 'o':
                case 'v':
                case 'w':
                case 'x':
                    return ch;

                default: return 0;
            }
        }

        if (op == 'W') {
            switch (ch) {
                case 'b': return 'P';
                case 'P': return 'b';
                case 'd': return 'q';
                case 'q': return 'd';
                case 'M': return 'W';
                case 'W': return 'M';
                case 'p': return 'b';

                case 'B':
                case 'C':
                case 'D':
                case 'E':
                case 'H':
                case 'I':
                case 'K':
                case 'O':
                case 'X':
                case 'c':
                case 'o':
                case 'x':
                    return ch;

                default: return 0;
            }
        }

        return 0;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int r = sc.nextInt();
        int c = sc.nextInt();

        char[][] a = new char[r][c];

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                a[i][j] = (char) sc.nextInt();
            }
        }

        String s = sc.next().toUpperCase();
        int n = s.length();

        int sum = 0;

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {

                char ch = a[i][j];
                boolean valid = true;

                int start = (i + j) % n;

                for (int k = 0; k < n; k++) {

                    char op = s.charAt((start + k) % n);

                    ch = reflect(ch, op);

                    if (ch == 0) {
                        valid = false;
                        break;
                    }
                }

                if (valid) {
                    sum += (int) ch;
                }
            }
        }

        System.out.print(sum);
        sc.close();
    }
}