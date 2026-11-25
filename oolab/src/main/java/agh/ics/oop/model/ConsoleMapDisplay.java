package agh.ics.oop.model;

public class ConsoleMapDisplay implements MapChangeListener {
    private int updatesCount = 0;

    @Override
    public void mapChanged(WorldMap worldMap, String message) {
        updatesCount++;
        System.out.println(message);
        System.out.println(worldMap);
        System.out.println("Liczba aktualizacji: " + updatesCount);
    }
}