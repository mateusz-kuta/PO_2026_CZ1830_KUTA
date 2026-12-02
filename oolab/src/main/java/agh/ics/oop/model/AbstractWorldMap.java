package agh.ics.oop.model;
import agh.ics.oop.model.util.MapVisualizer;
import java.util.*;

public abstract class AbstractWorldMap implements WorldMap {
    protected final Map<Vector2d, Animal> animals = new HashMap<>();
    protected final MapVisualizer visualizer = new MapVisualizer(this);
    private final List<MapChangeListener> listeners = new ArrayList<>();
    private final UUID id = UUID.randomUUID();

    @Override
    public void place(Animal animal) {
        Vector2d position = animal.getPosition();
        if (canMoveTo(position)) {
            animals.put(position, animal);
            mapChanged("Animal placed at " + position);
        }
        else {
            throw new IllegalArgumentException("Position " + position + " is not correct");
        }
    }

    @Override
    public void move(Animal animal, MoveDirection direction) {
        Vector2d oldPosition = animal.getPosition();
        if (animals.get(oldPosition) == animal) {
            animals.remove(oldPosition);
            animal.move(direction, this);
            animals.put(animal.getPosition(), animal);

            if (oldPosition.equals(animal.getPosition())) {
                mapChanged("Animal at " + oldPosition + " did not change position (" + direction + ")");
            } else {
                mapChanged("Animal moved from " + oldPosition + " to " + animal.getPosition() + " (" + direction + ")");
            }
        }
    }

    @Override
    public boolean isOccupied(Vector2d position) {
        return objectAt(position) != null;
    }

    @Override
    public WorldElement objectAt(Vector2d position) {
        return animals.get(position);
    }

    @Override
    public boolean canMoveTo(Vector2d position) {
        return !animals.containsKey(position);
    }

    @Override
    public String toString() {
        Boundary bounds = getCurrentBounds();
        return visualizer.draw(bounds.lowerLeft(), bounds.upperRight());
    }

    @Override
    public Collection<WorldElement> getElements() {
        return new ArrayList<>(animals.values());
    }

    protected abstract Boundary getCurrentBounds();

    public void addListener(MapChangeListener listener) {
        listeners.add(listener);
    }

    public void removeListener(MapChangeListener listener) {
        listeners.remove(listener);
    }

    private void mapChanged(String message) {
        for (MapChangeListener listener : listeners) {
            listener.mapChanged(this, message);
        }
    }

    @Override
    public UUID getId()  {
        return id;
    }
}