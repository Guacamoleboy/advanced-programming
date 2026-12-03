package portfolioFour;

import java.util.Arrays;
import java.util.Locale;
import java.util.function.Function;

public class CycleBenchmark {

    // Attributes
    private static final int ROOM_COUNT = 1_000_000;
    private static final int ENTRY_INDEX = 750_000;
    private static final int WARMUP_RUNS = 2;
    private static final int MEASURED_RUNS = 5;

    // _________________________________________________________________________________________________________________

    public void run() {

        Room head = RoomRoute.createNumberedRoute(ROOM_COUNT, ENTRY_INDEX);
        Room expectedEntry = head;
        for (int index = 0; index < ENTRY_INDEX; index++) {
            expectedEntry = expectedEntry.next;
        }
        CycleResult expected = new CycleResult(expectedEntry, ROOM_COUNT - ENTRY_INDEX, ENTRY_INDEX);

        System.out.printf(Locale.ROOT, "%nCycle detection on %,d rooms%n", ROOM_COUNT);
        System.out.printf("Tail length: %d | Cycle length: %d%n", expected.tailLength(), expected.cycleLength());
        System.out.printf("Median of %d runs after %d warm-up runs (route creation and output excluded)%n", MEASURED_RUNS, WARMUP_RUNS);

        double floydMillis = measure(head, expected, new FloydCycleDetector()::findCycle);
        double logbookMillis = measure(head, expected, new LogbookCycleDetector()::findCycle);
        int logbookEntries = expected.tailLength() + expected.cycleLength();

        System.out.printf(Locale.ROOT, "Floyd:   %7.2f ms | O(1) extra space, constant number of references%n", floydMillis);
        System.out.printf(Locale.ROOT, "HashSet: %7.2f ms | O(n) extra space, %,d stored rooms%n", logbookMillis, logbookEntries);
        System.out.println("Both use O(n) time with expected constant-time HashSet operations.");

    }

    // _________________________________________________________________________________________________________________

    private double measure(Room head, CycleResult expected, Function<Room, CycleResult> findCycle) {

        long[] samples = new long[MEASURED_RUNS];
        for (int run = 0; run < WARMUP_RUNS + MEASURED_RUNS; run++) {
            long start = System.nanoTime();
            CycleResult result = findCycle.apply(head);
            long elapsed = System.nanoTime() - start;

            if (!result.equals(expected)) {
                throw new IllegalStateException("Unexpected result from cycle detection: " + result);
            }

            if (run >= WARMUP_RUNS) {
                samples[run - WARMUP_RUNS] = elapsed;
            }
        }

        Arrays.sort(samples);
        return samples[samples.length / 2] / 1_000_000.0;

    }

}
