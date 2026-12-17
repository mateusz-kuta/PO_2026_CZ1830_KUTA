package agh.ics.oop.presenter;
import agh.ics.oop.Simulation;
import agh.ics.oop.model.*;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.geometry.VPos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import java.util.List;

public class SimulationPresenter implements MapChangeListener {
    private static final int CELL_WIDTH = 40;
    private static final int BORDER_WIDTH = 2;
    private static final int BORDER_OFFSET = BORDER_WIDTH / 2;

    private WorldMap worldMap;

    @FXML
    private Canvas mapGrid;

    @FXML
    private Label moveInfoLabel;

    public void setWorldMap(WorldMap map) {
        this.worldMap = map;
    }

    private void drawMap(WorldMap worldMap) {
        Boundary bounds = worldMap.getCurrentBounds();
        int columns = bounds.upperRight().getX() - bounds.lowerLeft().getX() + 1;
        int rows = bounds.upperRight().getY() - bounds.lowerLeft().getY() + 1;

        mapGrid.setWidth(columns * CELL_WIDTH + BORDER_WIDTH);
        mapGrid.setHeight(rows * CELL_WIDTH + BORDER_WIDTH);
        clearGrid();
        drawGrid();
        drawElements(bounds);
    }

    private void clearGrid() {
        GraphicsContext graphics = mapGrid.getGraphicsContext2D();
        graphics.setFill(Color.WHITE);
        graphics.fillRect(0, 0, mapGrid.getWidth(), mapGrid.getHeight());
    }

    private void drawGrid() {
        GraphicsContext graphics = mapGrid.getGraphicsContext2D();
        graphics.setStroke(Color.BLACK);
        graphics.setLineWidth(BORDER_WIDTH);

        for (int x = 0; x < mapGrid.getWidth() + 1; x += CELL_WIDTH) {
            graphics.strokeLine(x + BORDER_OFFSET, 0, x + BORDER_OFFSET, mapGrid.getHeight());
        }
        for (int y = 0; y < mapGrid.getHeight() + 1; y += CELL_WIDTH) {
            graphics.strokeLine(0, y + BORDER_OFFSET, mapGrid.getWidth(), y + BORDER_OFFSET);
        }
    }

    private void drawElements(Boundary bounds) {
        GraphicsContext graphics = mapGrid.getGraphicsContext2D();
        configureFont(graphics, 20, Color.GREEN);

        for (WorldElement element : worldMap.getElements()) {
            Vector2d position = element.getPosition();
            int column = position.getX() - bounds.lowerLeft().getX();
            int row = bounds.upperRight().getY() - position.getY();
            graphics.fillText(worldMap.objectAt(position).toString(),
                    column * CELL_WIDTH + CELL_WIDTH / 2.0 + BORDER_OFFSET,
                    row * CELL_WIDTH + CELL_WIDTH / 2.0 + BORDER_OFFSET);
        }
    }

    private void configureFont(GraphicsContext graphics, int size, Color black) {
        graphics.setTextAlign(TextAlignment.CENTER);
        graphics.setTextBaseline(VPos.CENTER);
        graphics.setFont(new Font("Arial", size));
        graphics.setFill(black);
    }

    @Override
    public void mapChanged(WorldMap changedMap, String message) {
        Platform.runLater(() -> {
            drawMap(worldMap);
            moveInfoLabel.setText(message);
        });
    }

    public void startSimulation(List<MoveDirection> directions) {
        WorldMap map = new GrassField(10);
        setWorldMap(map);
        map.addListener(this);

        List<Vector2d> positions = List.of(new Vector2d(2, 2), new Vector2d(3, 4));
        Simulation simulation = new Simulation(positions, directions, map);
        new SimulationEngine(List.of(simulation)).runAsync();
    }
}