package views;

import controller.UserHandler;
import entitymodel.Courier;
import entitymodel.User;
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

public class EditProfileView {
	private Stage stage;
	private User currentUser;
	private UserHandler userHandler;

	public EditProfileView(Stage stage, User user) {
		this.stage = stage;
		this.currentUser = user; // Store currently logged in user role
		this.userHandler = new UserHandler();
	}

	public void show() {
		// Root Layout setup
		VBox root = new VBox(20);
		root.setPadding(new Insets(30));
		root.setAlignment(Pos.CENTER);

		// Apply a light background color via CSS styling
		root.setStyle("-fx-background-color: #fcfcfc;");

		// Title setup
		Label lblTitle = new Label("Edit Profile");
		lblTitle.setFont(Font.font("Arial", FontWeight.BOLD, 24));
		lblTitle.setStyle("-fx-text-fill: #333;");

		// Form Layout
		GridPane grid = new GridPane();
		grid.setVgap(15);
		grid.setHgap(10);
		grid.setAlignment(Pos.CENTER);

		// Input fields, initialize textfields with data from currentUser
		TextField txtName = new TextField(currentUser.getName());
		txtName.setPromptText("Full Name");
		txtName.setPrefWidth(250);

		// Email is usually a unique identifier, so we disable editing here
		TextField txtEmail = new TextField(currentUser.getEmail());
		txtEmail.setDisable(true);
		txtEmail.setStyle("-fx-opacity: 0.8; -fx-background-color: #e0e0e0;");

		PasswordField txtPass = new PasswordField();
		txtPass.setText(currentUser.getPassword());
		txtPass.setPromptText("Password (min 6 chars)");

		TextField txtPhone = new TextField(currentUser.getPhone());
		txtPhone.setPromptText("Phone Number");

		TextArea txtAddress = new TextArea(currentUser.getAddress());
		txtAddress.setPrefHeight(60);
		txtAddress.setPrefWidth(250);
		txtAddress.setWrapText(true); // Wraps text to next line if it gets too long

		// Gender is typically hard to change after registration, so it is disabled
		TextField txtGender = new TextField(currentUser.getGender());
		txtGender.setDisable(true);
		txtGender.setStyle("-fx-opacity: 0.8; -fx-background-color: #e0e0e0;");

		// A container to hold vehicle details, only shown if the user is a Courier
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
		grid.add(new Label("Gender:"), 0, 5);
		grid.add(txtGender, 1, 5);

		VBox courierPane = new VBox(10);
		courierPane.setAlignment(Pos.CENTER);
		courierPane.setStyle(
				"-fx-border-color: #ddd; -fx-border-radius: 5; -fx-padding: 15; -fx-background-color: #f9f9f9;");

		TextField txtVehicleType = new TextField();
		TextField txtVehiclePlate = new TextField();

		// Check if the current user object is an instance of the Courier subclass
		if (currentUser instanceof Courier) {
			Courier c = (Courier) currentUser; // Cast User to Courier to access vehicle methods
			txtVehicleType.setText(c.getVehicleType());
			txtVehiclePlate.setText(c.getVehiclePlate());

			GridPane courierGrid = new GridPane();
			courierGrid.setVgap(10);
			courierGrid.setHgap(10);
			courierGrid.setAlignment(Pos.CENTER);

			courierGrid.add(new Label("Vehicle Type:"), 0, 0);
			courierGrid.add(txtVehicleType, 1, 0);
			courierGrid.add(new Label("Vehicle Plate:"), 0, 1);
			courierGrid.add(txtVehiclePlate, 1, 1);

			courierPane.getChildren().addAll(new Label("Courier Details"), courierGrid);

			// Make the panel visible
			courierPane.setVisible(true);
			courierPane.setManaged(true);
		} else {
			// Hide the panel if the user is not a courier
			courierPane.setVisible(false);
			courierPane.setManaged(false);
		}

		// Button setup
		HBox buttonBox = new HBox(15);
		buttonBox.setAlignment(Pos.CENTER);

		Button btnUpdate = new Button("Update Profile");

		// CSS for an Orange button
		btnUpdate.setStyle(
				"-fx-background-color: #FFA500; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand;");
		btnUpdate.setPrefWidth(120);

		Button btnBack = new Button("Cancel");
		// CSS for a Grey button
		btnBack.setStyle("-fx-background-color: #ccc; -fx-text-fill: black; -fx-cursor: hand;");
		btnBack.setPrefWidth(80);

		buttonBox.getChildren().addAll(btnBack, btnUpdate);

		// Update Button Logic
		btnUpdate.setOnAction(e -> {
			// Determine vehicle data (only if user is a courier, otherwise null)
			String vType = (currentUser instanceof Courier) ? txtVehicleType.getText() : null;
			String vPlate = (currentUser instanceof Courier) ? txtVehiclePlate.getText() : null;

			// Call Controller to update database
			String result = userHandler.editProfile(currentUser.getId(), txtName.getText(), txtEmail.getText(),
					txtPass.getText(), txtPhone.getText(), txtAddress.getText(), currentUser.getGender(), vType,
					vPlate);

			if (result.equals("Success")) {
				showAlert(Alert.AlertType.INFORMATION, "Success", "Profile Updated Successfully!");

				// Update local currentUser Immediately
				currentUser.setName(txtName.getText());
				currentUser.setPassword(txtPass.getText());
				currentUser.setPhone(txtPhone.getText());
				currentUser.setAddress(txtAddress.getText());

				if (currentUser instanceof Courier) {
					((Courier) currentUser).setVehicleType(vType);
					((Courier) currentUser).setVehiclePlate(vPlate);
				}

				// Return to dashboard with updated user object
				new DashboardView(stage, currentUser).show();
			} else {
				showAlert(Alert.AlertType.ERROR, "Update Failed", result);
			}
		});

		// Back button logic
		btnBack.setOnAction(e -> {
			new DashboardView(stage, currentUser).show();
		});

		// Finalize Scene
		root.getChildren().addAll(lblTitle, grid, courierPane, buttonBox);

		Scene scene = new Scene(root, 500, 750);
		stage.setScene(scene);
		stage.setTitle("JoyMarket - Edit Profile");
		stage.show();
	}

	// Display alerts method
	private void showAlert(Alert.AlertType type, String title, String content) {
		Alert alert = new Alert(type);
		alert.setTitle(title);
		alert.setHeaderText(null);
		alert.setContentText(content);
		alert.showAndWait();
	}
}