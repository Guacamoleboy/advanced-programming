package portfolioFour;

import java.util.HashSet;

// Learning
// ________
//
// Room uses reference equality, so rooms that share a name still get distinct entries.
// The first room added twice is the entry to the cycle.

public class LogbookCycleDetector {

    // Attributes

    // _________________________________________________________________________________________________________________

    public CycleResult findCycle(Room head) {

        HashSet<Room> visited = new HashSet<>();
        Room currentRoom = head;

        while (currentRoom != null) {
            if (!visited.add(currentRoom)) {
                int cycleLength = CycleResult.countCycle(currentRoom);
                return new CycleResult(currentRoom, cycleLength, visited.size() - cycleLength);
            }
            currentRoom = currentRoom.next;
        }

        return new CycleResult(null, 0, 0);

    }

}
