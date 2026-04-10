package application;

import javafx.application.Application;
import javafx.stage.Stage;
import view.LoginRegisterView;

public class Main extends Application {
	// Create and load the LoginRegister view into the  stage
    @Override
    public void start(Stage stage) {
        new LoginRegisterView().start(stage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}