package portfolioFour;

public record CycleResult(Room entry, int cycleLength, int tailLength) {

    // Attributes

    // _________________________________________________________________________________________________________________

    public boolean hasCycle() {

        return entry != null;

    }

    // _________________________________________________________________________________________________________________

    static int countCycle(Room roomInCycle) {

        int cycleLength = 1;
        Room currentRoom = roomInCycle.next;

        while (currentRoom != roomInCycle) {
            cycleLength++;
            currentRoom = currentRoom.next;
        }

        return cycleLength;

    }

}
