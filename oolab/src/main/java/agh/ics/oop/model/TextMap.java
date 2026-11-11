package agh.ics.oop.model;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TextMap implements WorldNumberPositionMap<String, Integer> {
    private final List<String> data = new ArrayList<>();

    @Override
    public boolean canMoveTo(Integer position) {
        return position >= 0 && position < data.size();
    }

    @Override
    public boolean place(String text) {
        data.add(text);
        return true;
    }

    @Override
    public void move(String text, MoveDirection direction) {
        int index = data.indexOf(text);
        if (index == -1) {
            return;
        }

        int targetIndex = switch (direction) {
            case FORWARD, RIGHT -> index + 1;
            case BACKWARD, LEFT -> index - 1;
        };

        if (canMoveTo(targetIndex)) {
            Collections.swap(data, index, targetIndex);
        }
    }

    @Override
    public boolean isOccupied(Integer position) {
        return canMoveTo(position);
    }

    @Override
    public String objectAt(Integer position) {
        if (canMoveTo(position)) {
            return data.get(position);
        }
        return null;
    }

    @Override
    public String toString() {
        return data.toString();
    }
}
