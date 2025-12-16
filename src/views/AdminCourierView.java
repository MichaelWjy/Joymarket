package views;

import controller.CourierHandler;
import entitymodel.Courier;
import entitymodel.User;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

// Allow admin to view listed couriers
public class AdminCourierView {
	private Stage stage;
	private User currentUser;
	private CourierHandler courierHandler;

	public AdminCourierView(Stage stage, User user) {
		this.stage = stage;
		this.currentUser = user;
		// Init the controller
		this.courierHandler = new CourierHandler();
	}

	public void show() {
		// Root layout setup
		VBox root = new VBox(15);
		root.setPadding(new Insets(20));
		root.setAlignment(Pos.CENTER);

		// Title
		Label lblTitle = new Label("List of Couriers");
		lblTitle.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

		// List rendering
		ListView<HBox> listView = new ListView<>();

		// Loop through the list of Courier objects returned by the controller
		for (Courier c : courierHandler.getAllCouriers()) {
			// Create a horizontal container (row) for each courier entry
			HBox row = new HBox(15);
			row.setPadding(new Insets(10));
			row.setAlignment(Pos.CENTER_LEFT);

			// Create a vertical container for the text details
			VBox infoBox = new VBox(5);

			// 1. Name Display
			Label lblName = new Label("Name: " + c.getName());
			lblName.setStyle("-fx-font-weight: bold;");

			// 2. Contact Details (Email & Phone)
			Label lblDetails = new Label(String.format("Email: %s | Phone: %s", c.getEmail(), c.getPhone()));

			// 3. Vehicle Details
			Label lblVehicle = new Label(
					String.format("Vehicle: %s | Plate: %s", c.getVehicleType(), c.getVehiclePlate()));
			lblVehicle.setStyle("-fx-text-fill: #555;");

			// Add all labels to the info box
			infoBox.getChildren().addAll(lblName, lblDetails, lblVehicle);
			row.getChildren().add(infoBox);

			listView.getItems().add(row);
		}

		// Empty state handling
		if (listView.getItems().isEmpty()) {
			listView.setPlaceholder(new Label("No couriers registered."));
		}

		// Return to the Dashboard, passing the current user to keep them logged in
		Button btnBack = new Button("Back");
		btnBack.setOnAction(e -> new DashboardView(stage, currentUser).show());

		root.getChildren().addAll(lblTitle, listView, btnBack);

		// Finalize Scene
		Scene scene = new Scene(root, 600, 500);
		stage.setScene(scene);
		stage.setTitle("JoyMarket - Couriers");
		stage.show();
	}
}