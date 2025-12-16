package views;

import controller.OrderHandler;
import entitymodel.OrderHeader;
import entitymodel.User;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.List;

// Class to allow all admin view user orders.
public class AdminAllOrdersView {
	private Stage stage;
	private User currentUser;
	private OrderHandler orderHandler;

	public AdminAllOrdersView(Stage stage, User user) {
		this.stage = stage;
		this.currentUser = user;
		this.orderHandler = new OrderHandler();
	}

	public void show() {
		// Root layout setup
		VBox root = new VBox(15);
		root.setPadding(new Insets(20));
		root.setAlignment(Pos.CENTER);

		// Title
		Label lblTitle = new Label("All System Orders");
		// CSS styling directly in code for font size and weight
		lblTitle.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

		// List rendering logic
		ListView<HBox> listView = new ListView<>();
		List<OrderHeader> allOrders = orderHandler.getAllOrders();

		// Check if there are no orders
		if (allOrders.isEmpty()) {
			// Display a simple label inside the empty list
			listView.setPlaceholder(new Label("No Order Available"));
		} else {
			// Loop through every order retrieved from the database
			for (OrderHeader o : allOrders) {
				HBox row = new HBox(15);
				row.setPadding(new Insets(10));

				VBox infoBox = new VBox(5);
				// Display Order ID and the Customer who bought it
				Label lblId = new Label("Order #" + o.getIdOrder() + " (Cust ID: " + o.getIdCustomer() + ")");
				lblId.setStyle("-fx-font-weight: bold;");

				// Format the Date and Total Amount (using %.2f for currency decimal formatting)
				Label lblDetails = new Label(
						String.format("Date: %s | Total: Rp %.2f", o.getOrderedAt(), o.getTotalAmount()));
				Label lblStatus = new Label("Status: " + o.getStatus());

				// Change text color based on the status string
				if (o.getStatus().equalsIgnoreCase("Pending"))
					lblStatus.setStyle("-fx-text-fill: red; font-weight: bold;");
				else if (o.getStatus().equalsIgnoreCase("Processed"))
					lblStatus.setStyle("-fx-text-fill: orange; font-weight: bold;");
				else if (o.getStatus().equalsIgnoreCase("Delivered"))
					lblStatus.setStyle("-fx-text-fill: green; font-weight: bold;");

				// Assemble the text block
				infoBox.getChildren().addAll(lblId, lblDetails, lblStatus);
				row.getChildren().add(infoBox);

				listView.getItems().add(row);
			}
		}

		// Back button logic
		Button btnBack = new Button("Back");
		btnBack.setOnAction(e -> new DashboardView(stage, currentUser).show());

		root.getChildren().addAll(lblTitle, listView, btnBack);

		// Finalize scene
		Scene scene = new Scene(root, 650, 500);
		stage.setScene(scene);
		stage.setTitle("JoyMarket - All Orders");
		stage.show();
	}
}