package agh.ics.oop.model;

public class Animal {
    private MapDirection orientation ;
    private Vector2d position;

    private static final Vector2d LOWER_BOUND = new Vector2d(0, 0);
    private static final Vector2d UPPER_BOUND = new Vector2d(4, 4);

    public Animal() {
        this.position = new Vector2d(2, 2);
        this.orientation = MapDirection.NORTH;
    }

    public Animal(Vector2d initialPosition) {
        this.position = initialPosition;
        this.orientation = MapDirection.NORTH;
    }

    @Override
    public String toString() {
        return this.position.toString() + " " + this.orientation.toString();
    }

    public boolean isAt(Vector2d position) {
        return this.position.equals(position);
    }

    public boolean move(MoveDirection direction) {
        switch (direction) {
            case RIGHT -> {
                this.orientation = this.orientation.next();
                return true;
            }
            case LEFT -> {
                this.orientation = this.orientation.previous();
                return true;
            }
            case FORWARD -> {
                Vector2d step = this.orientation.toUnitVector();
                Vector2d newPosition = this.position.add(step);
                if (newPosition.follows(LOWER_BOUND) && newPosition.precedes(UPPER_BOUND)) {
                    this.position = newPosition;
                    return true;
                }
                return false;
            }
            case BACKWARD -> {
                Vector2d step = this.orientation.toUnitVector();
                Vector2d newPosition = this.position.subtract(step);
                if (newPosition.follows(LOWER_BOUND) && newPosition.precedes(UPPER_BOUND)) {
                    this.position = newPosition;
                    return true;
                }
                return false;
            }
            default -> {
                return false;
            }
        }
    }
}
