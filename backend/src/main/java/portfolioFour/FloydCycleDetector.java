package portfolioFour;

// Learning
// ________
//
// The fast marker gains one room per iteration inside the cycle.
// The distance from the head to the entry matches the distance from the meeting
// point to the entry modulo the cycle length.

public class FloydCycleDetector {

    // Attributes

    // _________________________________________________________________________________________________________________

    public CycleResult findCycle(Room head) {

        return findCycle(head, null);

    }

    // _________________________________________________________________________________________________________________

    public CycleResult findCycle(Room head, CycleTrace trace) {

        Room meeting = findMeeting(head, trace);
        if (meeting == null) {
            return new CycleResult(null, 0, 0);
        }

        if (trace != null) {
            trace.printMeeting(meeting);
            trace.printHeader("Find the cycle entry (both markers move one room)");
            trace.printStep(0, head, meeting);
        }

        Room slow = head;
        Room fast = meeting;
        int tailLength = 0;

        while (slow != fast) {
            slow = slow.next;
            fast = fast.next;
            tailLength++;
            if (trace != null) {
                trace.printStep(tailLength, slow, fast);
            }
        }

        return new CycleResult(slow, CycleResult.countCycle(meeting), tailLength);

    }

    // _________________________________________________________________________________________________________________

    private Room findMeeting(Room head, CycleTrace trace) {

        Room slow = head;
        Room fast = head;
        int iteration = 0;

        if (trace != null) {
            trace.printHeader("Detect the cycle (markers move one and two rooms)");
            trace.printStep(0, slow, fast);
        }

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            iteration++;

            if (trace != null) {
                trace.printStep(iteration, slow, fast);
            }

            if (slow == fast) {
                return slow;
            }
        }

        return null;

    }

}
