package views;

import controller.UserHandler;
import entitymodel.User;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class LoginView {
	private Stage stage;
	private UserHandler userHandler;

	public LoginView(Stage stage) {
		this.stage = stage;
		this.userHandler = new UserHandler();
	}

	public void show() {
		// Configure layout and alignment for UI
		VBox root = new VBox(15);
		root.setPadding(new Insets(30));
		root.setAlignment(Pos.CENTER);

		Label lblTitle = new Label("JoyMarket Login");
		lblTitle.setFont(Font.font("Arial", FontWeight.BOLD, 24));

		// Email and Password input fields
		TextField txtEmail = new TextField();
		txtEmail.setPromptText("Email Address");
		txtEmail.setMaxWidth(300);

		PasswordField txtPass = new PasswordField();
		txtPass.setPromptText("Password");
		txtPass.setMaxWidth(300);

		Button btnLogin = new Button("Login");
		btnLogin.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-weight: bold;");
		btnLogin.setPrefWidth(100);

		Label lblRegister = new Label("Don't have an account?");
		Hyperlink linkRegister = new Hyperlink("Register Here");

		// Logic: Authentication Handler
		btnLogin.setOnAction(e -> {
			String email = txtEmail.getText();
			String pass = txtPass.getText();

			// Validate credentials using controller
			User user = userHandler.login(email, pass);

			if (user != null) {
				// Success, navigate to dashboard with user role
				new DashboardView(stage, user).show();
			} else {
				// Failure, show alert message
				showAlert(Alert.AlertType.ERROR, "Login Failed", "Invalid Email or Password");
			}
		});

		// Switch to Register View
		linkRegister.setOnAction(e -> {
			new RegisterView(stage).show();
		});

		root.getChildren().addAll(lblTitle, new Label("Email:"), txtEmail, new Label("Password:"), txtPass, btnLogin,
				lblRegister, linkRegister);

		Scene scene = new Scene(root, 400, 500);
		stage.setScene(scene);
		stage.setTitle("JoyMarket - Login");
		stage.show();
	}

	// Display alert dialogs method
	private void showAlert(Alert.AlertType type, String title, String content) {
		Alert alert = new Alert(type);
		alert.setTitle(title);
		alert.setHeaderText(null);
		alert.setContentText(content);
		alert.showAndWait();
	}
}