package ca.bcit.comp2121.assignment2;

public class assignment2 {
    public static void main(String[] args) {
        // Initial value as defined in the segment [cite: 303]
        long time = 500;
        int n = 50; // Testing value as requested in the assignment pattern [cite: 245, 321]

        // Outer loop: i = 1; i <= 2n [cite: 304]
        for (int i = 1; i <= 2 * n; i++) {
            // Increments time by 6 at the start of each outer loop [cite: 305]
            time = time + 6;

            // Inner loop: k = i + 7; k <= n + 7
            for (int k = i + 7; k <= n + 7; k++) {
                // Increments time by 12*k [cite: 307]
                time = time + 12 * k;
            }
        }

        System.out.println("Computed Time for n=" + n + ": " + time);
    }
}