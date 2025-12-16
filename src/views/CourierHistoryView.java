package views;

import controller.DeliveryHandler;
import entitymodel.OrderHeader;
import entitymodel.User;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;

// Handle UI for couriers to view their history.
public class CourierHistoryView {
	private Stage stage;
	private User currentUser;
	private DeliveryHandler deliveryHandler;

	public CourierHistoryView(Stage stage, User user) {
		this.stage = stage;
		this.currentUser = user;
		this.deliveryHandler = new DeliveryHandler();
	}

	public void show() {
		// Root layout setup
		VBox root = new VBox(10);
		root.setPadding(new Insets(20));

		// Title
		Label lblTitle = new Label("Completed Deliveries");
		lblTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

		// List rendering
		ListView<String> listView = new ListView<>();
		// Fetch all tasks assigned to this courier (both Pending and Delivered)
		List<OrderHeader> tasks = deliveryHandler.getAssignedDeliveries(currentUser.getId());

		boolean empty = true; // Flag to track if find any completed orders
		// Iterate through the tasks and filter them
		for (OrderHeader o : tasks) {
			// only want to show orders that are fully completed ("Delivered")
			if (o.getStatus().equals("Delivered")) {
				empty = false;

				// Format a simple string summary
				String item = String.format("Order #%s - Completed on %s - Rp %.2f", o.getIdOrder(),
						o.getOrderedAt().toString(), o.getTotalAmount());
				listView.getItems().add(item);
			}
		}

		// Empty handling
		if (empty)
			listView.getItems().add("No completed deliveries yet.");

		// Back Button
		Button btnBack = new Button("Back");
		btnBack.setOnAction(e -> new DashboardView(stage, currentUser).show());

		root.getChildren().addAll(lblTitle, listView, btnBack);

		// Finalize scene
		Scene scene = new Scene(root, 600, 500);
		stage.setScene(scene);
		stage.setTitle("JoyMarket - Delivery History");
		stage.show();
	}
}