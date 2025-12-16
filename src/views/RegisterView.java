package views;

import controller.UserHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class RegisterView {
	private Stage stage;
	private UserHandler userHandler;

	public RegisterView(Stage stage) {
		this.stage = stage;
		// Initialize the controller to handle logic
		this.userHandler = new UserHandler();
	}

	public void show() {
		// Root Layout setup
		// VBox to stack the title, form, and buttons vertically
		VBox root = new VBox(20);
		root.setPadding(new Insets(20));
		root.setAlignment(Pos.CENTER);

		// Title setup
		Label lblTitle = new Label("Register JoyMarket Account");
		lblTitle.setFont(Font.font("Arial", FontWeight.BOLD, 24));

		// Form setup
		GridPane grid = new GridPane();
		grid.setVgap(15);
		grid.setHgap(10);
		grid.setAlignment(Pos.CENTER);

		// Input fields Initialization
		TextField txtName = new TextField();
		txtName.setPromptText("Full Name"); // Hint text inside the box
		TextField txtEmail = new TextField();
		txtEmail.setPromptText("Email (@gmail.com)");
		PasswordField txtPass = new PasswordField();
		txtPass.setPromptText("Password (min 6 chars)");
		TextField txtPhone = new TextField();
		txtPhone.setPromptText("Phone Number");

		// TextArea for address (allows multiple lines)
		TextArea txtAddress = new TextArea();
		txtAddress.setPromptText("Full Address");
		txtAddress.setPrefHeight(60);
		txtAddress.setPrefWidth(200);

		// Gender selection
		Label lblGender = new Label("Gender:");
		ToggleGroup genderGroup = new ToggleGroup();
		RadioButton rbMale = new RadioButton("Male");
		rbMale.setToggleGroup(genderGroup);
		RadioButton rbFemale = new RadioButton("Female");
		rbFemale.setToggleGroup(genderGroup);

		// HBox to place Male and Female options side by side
		HBox genderBox = new HBox(10, rbMale, rbFemale);

		// Adding components to grid
		grid.add(new Label("Full Name:"), 0, 0);
		grid.add(txtName, 1, 0);
		grid.add(new Label("Email:"), 0, 1);
		grid.add(txtEmail, 1, 1);
		grid.add(new Label("Password:"), 0, 2);
		grid.add(txtPass, 1, 2);
		grid.add(new Label("Phone:"), 0, 3);
		grid.add(txtPhone, 1, 3);
		grid.add(new Label("Address:"), 0, 4);
		grid.add(txtAddress, 1, 4);
		grid.add(lblGender, 0, 5);
		grid.add(genderBox, 1, 5);

		// Register Button
		Button btnRegister = new Button("Register Now");
		Button btnBack = new Button("Back to Login");

		btnRegister.setOnAction(e -> {
			// Default user role
			String selectedRole = "Customer";
			String vType = "";
			String vPlate = "";

			// Determine selected gender
			String selectedGender = null;
			if (rbMale.isSelected())
				selectedGender = "Male";
			else if (rbFemale.isSelected())
				selectedGender = "Female";

			// Call controller to process registration
			String result = userHandler.registerAccount(txtName.getText(), txtEmail.getText(), txtPass.getText(),
					txtPhone.getText(), txtAddress.getText(), selectedGender, selectedRole);

			// Handle the result from the controller
			// Registration success
			if (result.equals("Success")) {
				showAlert(Alert.AlertType.INFORMATION, "Success", "Registered successfully!");
				new LoginView(stage).show();
			} else {
				// Registration failed
				showAlert(Alert.AlertType.ERROR, "Registration Failed", result);
			}
		});

		// Back button to LoginView
		btnBack.setOnAction(e -> new LoginView(stage).show());
		root.getChildren().addAll(lblTitle, grid, btnRegister, btnBack);

		stage.setScene(new Scene(root, 500, 600));
		stage.setTitle("JoyMarket - Register");
		stage.show();
	}

	// Display alerts method
	private void showAlert(Alert.AlertType type, String title, String content) {
		Alert alert = new Alert(type);
		alert.setTitle(title);
		alert.setContentText(content);
		alert.showAndWait();
	}
}