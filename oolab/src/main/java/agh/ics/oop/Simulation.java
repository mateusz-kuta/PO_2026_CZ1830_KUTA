package agh.ics.oop;

import agh.ics.oop.model.Animal;
import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.Vector2d;
import agh.ics.oop.model.WorldMap;

import java.util.List;
import java.util.ArrayList;

public class Simulation {
    private final List<Animal> animals;
    private final List<MoveDirection> directions;
    private final WorldMap map;

    public Simulation(List<Vector2d> positions, List<MoveDirection> directions, WorldMap map) {
        this.animals = new ArrayList<>();
        this.directions = directions;
        this.map = map;

        if (positions != null) {
            for (Vector2d position : positions) {
                Animal animal = new Animal(position);
                if (this.map.place(animal)) {
                    this.animals.add(animal);
                }
            }
        }
    }

    public void run() {
        if (animals.isEmpty()) {
            return;
        }

        System.out.println("Stan początkowy: ");
        System.out.println(map);

        for (int i = 0; i < this.directions.size(); i++) {
            int index = i % this.animals.size();
            Animal currentAnimal = this.animals.get(index);
            MoveDirection direction = this.directions.get(i);
            map.move(currentAnimal, direction);
            System.out.println("Ruch " + (i + 1) +  "(" + direction + ")" + " dla zwierzaka na indeksie " + index + ":");
            System.out.println(map);
        }
    }

    public List<Animal> getAnimals() {
        return animals;
    }
}
