package portfolioFour;

public class CycleTrace {

    // Attributes
    private static final String STEP_FORMAT = "%-12s %-12s %-12s%n";

    // _________________________________________________________________________________________________________________

    public void printHeader(String phase) {

        System.out.println(phase);
        System.out.printf(STEP_FORMAT, "Iteration", "Slow", "Fast");

    }

    // _________________________________________________________________________________________________________________

    public void printStep(int iteration, Room slow, Room fast) {

        String step = iteration == 0 ? "Start" : Integer.toString(iteration);
        System.out.printf(STEP_FORMAT, step, roomName(slow), roomName(fast));

    }

    // _________________________________________________________________________________________________________________

    public void printMeeting(Room meeting) {

        System.out.printf("Meeting point: %s%n%n", meeting.name);

    }

    // _________________________________________________________________________________________________________________

    public void printResult(CycleResult result) {

        if (result.hasCycle()) {
            System.out.printf("Cycle entry: %s%nCycle length: %d%nTail length: %d%n", result.entry().name, result.cycleLength(), result.tailLength());
        } else {
            System.out.println("No cycle: the fast marker cannot move two more rooms.");
        }

    }

    // _________________________________________________________________________________________________________________

    private String roomName(Room room) {

        return room == null ? "-" : room.name;

    }

}
