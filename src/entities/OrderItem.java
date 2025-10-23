package entities;

public class OrderItem {
	Product product = new Product();
	
	private Integer quantity;
	private Double price = product.getPrice();
	
	public OrderItem() {
		
	}

	public OrderItem(Integer quantity, Double price) {
		this.quantity = quantity;
		this.price = price;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}
	public Double subTotal() {
		return price * quantity;
	}
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append(product.getName()
				+ ", $"
				+ String.format("%.2f, Quantity: ", price)
				+ quantity
				+ ", Subtotal: $"
				+String.format("%.2f%n", subTotal()));
		return sb.toString();
	}

}
