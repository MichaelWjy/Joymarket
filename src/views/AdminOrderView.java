package views;

import controller.CourierHandler;
import controller.DeliveryHandler;
import controller.OrderHandler;
import entitymodel.Courier;
import entitymodel.OrderHeader;
import entitymodel.User;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.List;

// Handles order view in the side of admin dashboards.
public class AdminOrderView {
	private Stage stage;
	private User currentUser;

	// 1. OrderHandler: To get the list of pending orders.
	private OrderHandler orderHandler = new OrderHandler();
	// 2. CourierHandler: To get the list of available couriers for the dropdown.
	private CourierHandler courierHandler = new CourierHandler();
	// 3. DeliveryHandler: To actually perform the "Assign" action in the database.
	private DeliveryHandler deliveryHandler = new DeliveryHandler();

	public AdminOrderView(Stage stage, User user) {
		this.stage = stage;
		this.currentUser = user;
	}

	public void show() {
		// Root layout setup
		VBox root = new VBox(10);
		root.setPadding(new Insets(20));
		Label lblTitle = new Label("Assign Orders to Courier");
		lblTitle.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

		// Data Fetching
		// 1. Fetch all couriers once (to populate the dropdowns for every row)
		List<Courier> courierList = courierHandler.getAllCouriers();

		ListView<HBox> listView = new ListView<>();

		// 2. Fetch only orders that are currently "Pending"
		List<OrderHeader> pendingOrders = orderHandler.getPendingOrders();

		// Handle empty state
		if (pendingOrders.isEmpty()) {
			listView.setPlaceholder(new Label("No pending orders available."));
		}

		// List construction
		for (OrderHeader o : pendingOrders) {
			// Create a row for each order
			HBox row = new HBox(10);
			row.setStyle("-fx-alignment: center-left;");

			// Order ID Label
			Label lblId = new Label("Order #" + o.getIdOrder());
			lblId.setMinWidth(80);
			lblId.setStyle("-fx-font-weight: bold;");

			// Order Amount Label
			Label lblDetail = new Label("Rp " + o.getTotalAmount());
			lblDetail.setMinWidth(100);

			// Courier selection
			ComboBox<Courier> cmbCourier = new ComboBox<>();
			cmbCourier.getItems().addAll(courierList);
			cmbCourier.setPromptText("Select Courier");

			cmbCourier.setCellFactory(param -> new ListCell<Courier>() {
				@Override
				protected void updateItem(Courier item, boolean empty) {
					super.updateItem(item, empty);
					if (empty || item == null)
						setText(null);
					// How the item looks in the dropdown list
					else
						setText(item.getName() + " (" + item.getVehiclePlate() + ")");
				}
			});

			// Ensure the selected value (the button itself) also uses this format
			cmbCourier.setButtonCell(cmbCourier.getCellFactory().call(null));

			// Assign button
			Button btnAssign = new Button("Assign");
			btnAssign.setStyle("-fx-background-color: #009688; -fx-text-fill: white;");

			// Assign logic
			btnAssign.setOnAction(e -> {
				// Get selected courier from the dropdown
				Courier c = cmbCourier.getValue();

				// Validation: Ensure a courier is actually selected
				if (c == null) {
					new Alert(Alert.AlertType.WARNING, "Please select a courier first!").show();
					return;
				}

				// Call Controller to update database
				String res = deliveryHandler.assignCourierToOrder(o.getIdOrder(), c.getId());

				if (res.equals("Success")) {
					new Alert(Alert.AlertType.INFORMATION, "Courier Assigned Successfully!").showAndWait();
					// Call show() again to reload the list (the assigned order will disappear)
					show();
				} else {
					new Alert(Alert.AlertType.ERROR, "Failed: " + res).show();
				}
			});

			// Assemble the row
			row.getChildren().addAll(lblId, lblDetail, cmbCourier, btnAssign);
			listView.getItems().add(row);
		}

		// Back button
		Button btnBack = new Button("Back");
		btnBack.setOnAction(e -> new DashboardView(stage, currentUser).show());

		root.getChildren().addAll(lblTitle, listView, btnBack);
		stage.setScene(new Scene(root, 700, 500));
		stage.setTitle("JoyMarket - Assign Orders");
		stage.show();
	}
}