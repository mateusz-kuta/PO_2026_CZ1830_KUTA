package agh.ics.oop;
import agh.ics.oop.model.Animal;
import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.Vector2d;
import java.util.List;
import java.util.ArrayList;

public class Simulation {
    final List<Animal> animals;
    private final List<MoveDirection> directions;

    public Simulation(List<Vector2d> positions, List<MoveDirection> directions) {
        this.animals = new ArrayList<>();
        this.directions = directions;

        if (positions != null) {
            for (Vector2d position : positions) {
                this.animals.add(new Animal(position));
            }
        }
    }

    public void run() {
        if (this.animals == null || this.animals.isEmpty() || this.directions == null || this.directions.isEmpty()) {
            return;
        }

        int count = this.animals.size();
        for (int i = 0; i < this.directions.size(); i++) {
            int index = i % count;
            Animal currAnimal = this.animals.get(index);
            MoveDirection direction = this.directions.get(i);
            currAnimal.move(direction);
            System.out.println("Zwierzę " + index + " : " + currAnimal);
        }
    }
}
