package agh.ics.oop;
import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.WorldMap;
import java.util.List;
import java.util.ArrayList;

public class Simulation<T, P> {
    private final List<T> objects;
    private final List<MoveDirection> directions;
    private final WorldMap<T, P> map;

    public Simulation(List<T> objects, List<MoveDirection> directions, WorldMap<T, P> map) {
        this.objects = new ArrayList<>();
        this.directions = directions;
        this.map = map;

        if (objects != null) {
            for (T object : objects) {
                if (this.map.place(object)) {
                    this.objects.add(object);
                }
            }
        }
    }

    public void run() {
        if (objects.isEmpty()) {
            return;
        }

        System.out.println("Stan początkowy: ");
        System.out.println(map);

        for (int i = 0; i < this.directions.size(); i++) {
            int index = i % this.objects.size();
            T currentObject = this.objects.get(index);
            MoveDirection direction = this.directions.get(i);
            map.move(currentObject, direction);
            System.out.println("Ruch " + (i + 1) +  " (" + direction + ")" + " dla obiektu na indeksie " + index + ":");
            System.out.println(map);
        }
    }

    public List<T> getObjects() {
        return objects;
    }
}
