package controller;

import java.util.List;
import entitymodel.Product;
import model.ProductModel;

public class ProductHandler {
	private ProductModel productModel = new ProductModel();

	// Get all products
	public List<Product> getAllProducts() {
		return productModel.getAllProducts();
	}

	// Get product detail by id
	public Product getProduct(String idProduct) {
		return productModel.getProduct(idProduct);
	}

	// Update stock validation
	public String updateStock(String idProduct, int newStock) {
		if (newStock < 0)
			return "Stock cannot be negative";
		boolean success = productModel.updateProductStock(idProduct, newStock);
		return success ? "Success" : "Database Error";
	}
}