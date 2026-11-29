/**
 * Future tests for the RNG system will call this Java program to do one
 * thing and do it well. Take in a number, spit out a bunch in return.
 * 
 * This is dynamic because the seeds used in this test are created by
 * a separate, hardware level random from the OS. Those seeds are then
 * fed into this program, hand back to Rustand finally compare the two,
 * ensuring mathematical accuracy.
 * 
 * args[0] --> seed
 * args[1] --> iterations
 *
 * SPDX-License-Identifier: GPL-3.0-only
 */

import java.util.Random;

class RNGCallsForDynTest {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.err.println("Expected seed and iteration count!");
            System.exit(1);
        }

        try {
            long seed = Long.parseLong(args[0]);
            int count = Integer.parseInt(args[1]);

            if (count <= 0) {
                throw new IllegalArgumentException("Invalid iteration count!");
            }

            Random rng = new Random(seed);

            for (int i = 0; i < count; i++) {
                System.out.println(rng.nextInt());
            }
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
    }
}
