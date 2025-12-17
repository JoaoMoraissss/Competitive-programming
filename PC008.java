import java.util.*;
import java.io.*;

public class PC008   {
  public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();
        int T = Integer.parseInt(br.readLine().trim());

        for (int tc = 0; tc < T; tc++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int battle = Integer.parseInt(st.nextToken());
            int greens = Integer.parseInt(st.nextToken());
            int blues  = Integer.parseInt(st.nextToken()); // sobreviventes
            //max-heaap
            PriorityQueue<Integer> green = new PriorityQueue<>(Collections.reverseOrder());
            PriorityQueue<Integer> blue  = new PriorityQueue<>(Collections.reverseOrder());

            for (int i = 0; i < greens; i++){
                green.add(Integer.parseInt(br.readLine().trim()));
            }
            for (int i = 0; i < blues; i++){
                blue.add(Integer.parseInt(br.readLine().trim()));
            }

            while (!green.isEmpty() && !blue.isEmpty()) {
                int fights = Math.min(battle, Math.min(green.size(), blue.size()));
                List<Integer> gSurv = new ArrayList<>(fights);
                List<Integer> bSurv = new ArrayList<>(fights);

                for (int i = 0; i < fights; i++) {
                    int g = green.poll();
                    int b = blue.poll();
                    if (g > b) gSurv.add(g - b);
                    else if (b > g) bSurv.add(b - g);
                }
                green.addAll(gSurv);
                blue.addAll(bSurv);
            }
            if (green.isEmpty() && blue.isEmpty()) {
                out.append("green and blue died\n");
            } else if (blue.isEmpty()) {
                out.append("green wins\n");
                while (!green.isEmpty()) out.append(green.poll()).append('\n');
            } else {
                out.append("blue wins\n");
                while (!blue.isEmpty()) out.append(blue.poll()).append('\n');
            }
            if (tc < T - 1) out.append('\n');
        }
        System.out.print(out);
    }
}
