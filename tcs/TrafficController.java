
import java.io.*;
import java.util.*;

public class TrafficController 
{

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        StringBuilder input = new StringBuilder();
        String line;

        while ((line = br.readLine()) != null) {
            input.append(line).append(" ");
        }

        StringTokenizer st = new StringTokenizer(input.toString());

        int N = Integer.parseInt(st.nextToken());

        long Gmin = Long.parseLong(st.nextToken());
        long Gmax = Long.parseLong(st.nextToken());
        long P = Long.parseLong(st.nextToken());
        long Q = Long.parseLong(st.nextToken());
        long B = Long.parseLong(st.nextToken());
        long C = Long.parseLong(st.nextToken());

        int previous = Integer.parseInt(st.nextToken()) - 1;

        long[] q = new long[N];
        long[] w = new long[N];
        long[] W = new long[N];
        long[] r = new long[N];

        long[] e = new long[N];
        long[] ew = new long[N];

        long[] p = new long[N];
        long[] pw = new long[N];

        for (int i = 0; i < N; i++) {

            q[i] = Long.parseLong(st.nextToken());
            w[i] = Long.parseLong(st.nextToken());
            W[i] = Long.parseLong(st.nextToken());
            r[i] = Long.parseLong(st.nextToken());

            e[i] = Long.parseLong(st.nextToken());
            ew[i] = Long.parseLong(st.nextToken());

            p[i] = Long.parseLong(st.nextToken());
            pw[i] = Long.parseLong(st.nextToken());

            if (q[i] == 0) w[i] = 0;
            if (e[i] == 0) ew[i] = 0;
            if (p[i] == 0) pw[i] = 0;
        }

        long total = 0;

        while (true) {

            boolean pending = false;

            for (int i = 0; i < N; i++) {
                if (q[i] > 0 || e[i] > 0 || p[i] > 0) {
                    pending = true;
                    break;
                }
            }

            if (!pending) break;

            int selected = -1;
            long best = -1;

            // Emergency priority
            for (int i = 0; i < N; i++) {

                if (e[i] > 0 && ew[i] > best) {
                    best = ew[i];
                    selected = i;
                }
            }

            // Pedestrian priority
            if (selected == -1) {

                best = -1;

                for (int i = 0; i < N; i++) {

                    if (p[i] > 0 && pw[i] >= P && pw[i] > best) {
                        best = pw[i];
                        selected = i;
                    }
                }
            }

            // Maximum waiting time
            if (selected == -1) {

                best = -1;

                for (int i = 0; i < N; i++) {

                    if (q[i] > 0 && w[i] >= W[i] && w[i] > best) {
                        best = w[i];
                        selected = i;
                    }
                }
            }

            // Congestion-aware selection
            if (selected == -1) {

                boolean other = false;

                for (int i = 0; i < N; i++) {

                    if (i != previous && q[i] > 0) {
                        other = true;
                        break;
                    }
                }

                best = Long.MIN_VALUE;

                for (int i = 0; i < N; i++) {

                    if (q[i] == 0 && p[i] == 0) continue;

                    if (i == previous && other) continue;

                    long score = 2L * q[i] + w[i];

                    if (q[i] >= Q) {
                        score += B;
                    }

                    if (score > best) {
                        best = score;
                        selected = i;
                    }
                }
            }

            if (selected == -1) break;

            long green = Gmin;

            if (q[selected] > 0) {

                if (r[selected] <= 0) break;

                green = q[selected] / r[selected];

                if (q[selected] % r[selected] != 0) {
                    green++;
                }
            }

            if (green < Gmin) green = Gmin;
            if (green > Gmax) green = Gmax;

            if (p[selected] > 0) {

                green += C;

                if (green > Gmax) {
                    green = Gmax;
                }
            }

            long remaining = green;

            // Serve emergency
            e[selected] = 0;
            ew[selected] = 0;

            // Serve pedestrian
            if (p[selected] > 0 && remaining >= C) {

                remaining -= C;

                p[selected] = 0;
                pw[selected] = 0;
            }

            // Serve vehicles
            if (remaining > 0 && q[selected] > 0) {

                long required = q[selected] / r[selected];

                if (q[selected] % r[selected] != 0) {
                    required++;
                }

                if (remaining >= required) {
                    q[selected] = 0;
                } else {
                    q[selected] -= remaining * r[selected];
                }
            }

            total += green;

            // Update waiting times
            for (int i = 0; i < N; i++) {

                if (q[i] > 0) w[i] += green;
                else w[i] = 0;

                if (e[i] > 0) ew[i] += green;
                else ew[i] = 0;

                if (p[i] > 0) pw[i] += green;
                else pw[i] = 0;
            }

            previous = selected;
        }

        System.out.print(total);
    }
}
