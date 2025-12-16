package main;

import javafx.application.Application;
import javafx.stage.Stage;
import utils.Connect;
import views.LoginView;

public class Main extends Application {

	// Launch Login View
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		launch(args);
	}

	@Override
	public void start(Stage primaryStage) throws Exception {
		// TODO Auto-generated method stub
		new LoginView(primaryStage).show();
	}
}
