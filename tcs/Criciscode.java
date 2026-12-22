import java.util.*;
import java.io.*;

public class Criciscode {

    static class State {
        String message;
        boolean[] locked;

        State(String message, ArrayList<Boolean> locks) {
            this.message = message;
            this.locked = new boolean[locks.size()];

            for (int i = 0; i < locks.size(); i++) {
                this.locked[i] = locks.get(i);
            }
        }
    }

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        StringBuilder message = new StringBuilder(br.readLine().trim());

        int P = Integer.parseInt(br.readLine().trim());

        String[] patterns = new String[P];

        for (int i = 0; i < P; i++) {
            patterns[i] = br.readLine().trim();
        }

        int Q = Integer.parseInt(br.readLine().trim());

        ArrayList<Boolean> locked = new ArrayList<>();

        for (int i = 0; i < message.length(); i++) {
            locked.add(false);
        }

        Stack<State> history = new Stack<>();

        StringBuilder output = new StringBuilder();

        for (int q = 0; q < Q; q++) {

            String line = br.readLine().trim();
            String[] parts = line.split("\\s+");

            String operation = parts[0];

            int L = message.length();

            switch (operation) {

                case "INSERT": {
                    int p = Integer.parseInt(parts[1]);
                    String text = parts[2];

                    if (p >= 1 && p <= L + 1) {

                        history.push(new State(
                            message.toString(), locked
                        ));

                        message.insert(p - 1, text);

                        for (int i = 0; i < text.length(); i++) {
                            locked.add(p - 1 + i, false);
                        }
                    }
                    break;
                }

                case "DELETE": {
                    int l = Integer.parseInt(parts[1]);
                    int r = Integer.parseInt(parts[2]);

                    if (l >= 1 && r >= l && r <= L) {

                        boolean valid = true;

                        for (int i = l - 1; i < r; i++) {
                            if (locked.get(i)) {
                                valid = false;
                                break;
                            }
                        }

                        if (valid) {

                            history.push(new State(
                                message.toString(), locked
                            ));

                            message.delete(l - 1, r);

                            for (int i = r - 1; i >= l - 1; i--) {
                                locked.remove(i);
                            }
                        }
                    }
                    break;
                }

                case "LOCK": {
                    int l = Integer.parseInt(parts[1]);
                    int r = Integer.parseInt(parts[2]);

                    if (l >= 1 && r >= l && r <= L) {

                        history.push(new State(
                            message.toString(), locked
                        ));

                        for (int i = l - 1; i < r; i++) {
                            locked.set(i, true);
                        }
                    }
                    break;
                }

                case "UNDO": {

                    if (!history.isEmpty()) {

                        State previous = history.pop();

                        message = new StringBuilder(previous.message);

                        locked.clear();

                        for (boolean b : previous.locked) {
                            locked.add(b);
                        }
                    }
                    break;
                }

                case "SCAN": {

                    int count = 0;

                    String current = message.toString();

                    for (String pattern : patterns) {

                        if (current.contains(pattern)) {
                            count++;
                        }
                    }

                    output.append(count).append('\n');
                    break;
                }
            }
        }

        output.append(message);

        System.out.print(output);
    }
}