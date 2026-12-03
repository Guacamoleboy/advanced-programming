package portfolioFour;

public class StationDemo {

    // Attributes
    private final FloydCycleDetector detector = new FloydCycleDetector();
    private final CycleTrace trace = new CycleTrace();

    // _________________________________________________________________________________________________________________

    public void run() {

        showRoute("Station with a cycle: A -> B -> C -> D -> E -> C", RoomRoute.createStation(false));
        showRoute("Station with an exit: A -> B -> C -> D -> E -> F", RoomRoute.createStation(true));
        showRoute("Empty route", null);

        Room selfLoop = new Room("A");
        selfLoop.next = selfLoop;
        showRoute("One room pointing to itself", selfLoop);

        Room entrance = new Room("Entrance");
        entrance.next = new Room("A");
        entrance.next.next = new Room("A");
        showRoute("Two different rooms with the same name: Entrance -> A -> A", entrance);

        showRoute("Four rooms without a cycle", RoomRoute.createNumberedRoute(4, -1));
        showRoute("Five rooms without a cycle", RoomRoute.createNumberedRoute(5, -1));

    }

    // _________________________________________________________________________________________________________________

    private void showRoute(String title, Room head) {

        System.out.println();
        System.out.println(title);
        trace.printResult(detector.findCycle(head, trace));

    }

}
