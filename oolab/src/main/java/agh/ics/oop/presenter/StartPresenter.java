package agh.ics.oop.presenter;
import agh.ics.oop.OptionsParser;
import agh.ics.oop.model.MoveDirection;
import agh.ics.oop.model.UnsupportedParameterException;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.List;

public class StartPresenter {

    @FXML
    private TextField movesField;

    @FXML
    private Label errorLabel;

    @FXML
    private void onSimulationStartClicked() throws IOException {
        List<MoveDirection> directions;
        try {
            directions = OptionsParser.parse(movesField.getText().trim().split("\\s+"));
        } catch (UnsupportedParameterException exception) {
            errorLabel.setText("Błąd parametrów: " + exception.getMessage());
            return;
        }
        errorLabel.setText("");

        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getClassLoader().getResource("simulation.fxml"));
        BorderPane viewRoot = loader.load();
        SimulationPresenter presenter = loader.getController();

        Stage stage = new Stage();
        stage.setScene(new Scene(viewRoot));
        stage.setTitle("Symulacja");
        stage.show();

        presenter.startSimulation(directions);
    }
}