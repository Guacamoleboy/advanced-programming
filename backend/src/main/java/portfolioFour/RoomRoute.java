package portfolioFour;

public class RoomRoute {

    // Attributes

    // _________________________________________________________________________________________________________________

    public static Room createStation(boolean hasExit) {

        Room roomA = new Room("A");
        Room roomB = new Room("B");
        Room roomC = new Room("C");
        Room roomD = new Room("D");
        Room roomE = new Room("E");
        Room roomF = new Room("F");

        roomA.next = roomB;
        roomB.next = roomC;
        roomC.next = roomD;
        roomD.next = roomE;
        roomE.next = hasExit ? roomF : roomC;

        return roomA;

    }

    // _________________________________________________________________________________________________________________

    public static Room createNumberedRoute(int roomCount, int cycleEntryIndex) {

        if (roomCount == 0) {
            return null;
        }

        Room head = new Room("0");
        Room lastRoom = head;
        Room cycleEntry = cycleEntryIndex == 0 ? head : null;

        for (int roomIndex = 1; roomIndex < roomCount; roomIndex++) {
            lastRoom.next = new Room(Integer.toString(roomIndex));
            lastRoom = lastRoom.next;
            if (roomIndex == cycleEntryIndex) {
                cycleEntry = lastRoom;
            }
        }

        lastRoom.next = cycleEntry;
        return head;

    }

}
