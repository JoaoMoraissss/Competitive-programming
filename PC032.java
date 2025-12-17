
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.Queue;
import java.util.StringTokenizer;

public class PC032 {
    
    // State class to hold current progress in BFS
    static class State {
        int pos;
        int speed;
        int moves;

        public State(int pos, int speed, int moves) {
            this.pos = pos;
            this.speed = speed;
            this.moves = moves;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // Use StringTokenizer for robust input parsing (handles varying whitespace)
        String line = br.readLine();
        if (line == null) return;
        
        StringTokenizer st = new StringTokenizer(line);
        if (!st.hasMoreTokens()) return;
        
        int numTestCases = Integer.parseInt(st.nextToken());

        for (int t = 0; t < numTestCases; t++) {
            // Read Acceleration and Braking (Scaled by 10)
            line = br.readLine();
            while (line != null && line.trim().isEmpty()) line = br.readLine();
            if (line == null) break;

            st = new StringTokenizer(line);
            int maxAccel = Integer.parseInt(st.nextToken()) / 10;
            int maxBrake = Integer.parseInt(st.nextToken()) / 10;

            // Parse the track
            // Track limits array. 100005 is sufficient for typical competitive limits.
            // We use 1-based indexing for convenience matching "units".
            int[] trackLimits = new int[100005]; 
            int totalLength = 0;

            st = new StringTokenizer(br.readLine());
            while (true) {
                // Handle case where track data spans multiple lines
                if (!st.hasMoreTokens()) {
                    String nextLine = br.readLine();
                    if (nextLine == null) break;
                    st = new StringTokenizer(nextLine);
                    if (!st.hasMoreTokens()) break;
                }

                int len = Integer.parseInt(st.nextToken());
                int limit = Integer.parseInt(st.nextToken());

                // '0 0' indicates end of track definition
                if (len == 0 && limit == 0) break;

                int scaledLimit = limit / 10;
                
                // Fill the track array
                for (int k = 0; k < len; k++) {
                    trackLimits[totalLength + 1 + k] = scaledLimit;
                }
                totalLength += len;
            }

            System.out.println(solve(maxAccel, maxBrake, trackLimits, totalLength));
        }
    }

    private static int solve(int maxAccel, int maxBrake, int[] trackLimits, int totalLength) {
        boolean[][] visited = new boolean[totalLength + 300][300];
        
        Queue<State> queue = new LinkedList<>();
        
        // Start: Pos 0, Speed 0, Moves 0
        queue.add(new State(0, 0, 0));
        visited[0][0] = true;

        while (!queue.isEmpty()) {
            State current = queue.poll();

            // Try all valid speed changes
            for (int delta = -maxBrake; delta <= maxAccel; delta++) {
                int nextSpeed = current.speed + delta;

                // Optimization: Speed must be positive to make progress.
                if (nextSpeed <= 0) continue;
                
                // Safety check: Don't exceed array bounds for speed
                if (nextSpeed >= 300) continue;

                int nextPos = current.pos + nextSpeed;

                // Check termination: strictly greater than totalLength
                if (nextPos > totalLength) {
                    // Check limits only up to the finish line
                    if (isValidMove(current.pos, totalLength, nextSpeed, trackLimits)) {
                        return current.moves + 1;
                    }
                } else {
                    // Normal move within the track
                    if (!visited[nextPos][nextSpeed]) {
                        if (isValidMove(current.pos, nextPos, nextSpeed, trackLimits)) {
                            visited[nextPos][nextSpeed] = true;
                            queue.add(new State(nextPos, nextSpeed, current.moves + 1));
                        }
                    }
                }
            }
        }
        return -1; // Should not happen given problem constraints
    }

    // Helper to check speed limits for all units passed
    private static boolean isValidMove(int startPos, int endPos, int speed, int[] trackLimits) {
        // We traverse units from startPos + 1 up to endPos
        for (int u = startPos + 1; u <= endPos; u++) {
            if (trackLimits[u] < speed) {
                return false;
            }
        }
        return true;
    }
}