package agh.ics.oop;
import agh.ics.oop.model.MoveDirection;

public class OptionsParser {
    public static MoveDirection[] parse(String[] args) {
        int counter = 0;
        for (String arg : args) {
            switch (arg) {
                case "f", "b", "r", "l" -> counter++;
            }
        }
        MoveDirection[] directions = new MoveDirection[counter];
        int index = 0;
        for (String arg : args) {
            switch (arg) {
                case "f" -> {
                    directions[index] = MoveDirection.FORWARD;
                    index++;
                }
                case "b" -> {
                    directions[index] = MoveDirection.BACKWARD;
                    index++;
                }
                case "r" -> {
                    directions[index] = MoveDirection.RIGHT;
                    index++;
                }
                case "l" -> {
                    directions[index] = MoveDirection.LEFT;
                    index++;
                }
            }
        }
        return directions;
    }
}
