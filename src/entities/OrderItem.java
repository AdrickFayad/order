package entities;

public class OrderItem {
	private Product product;
	private Integer quantity;
	private Double price = product.getPrice();
	
	public OrderItem() {
		
	}

	public OrderItem(Integer quantity, Double productPrice, Product product) {
	
		this.quantity = quantity;
		this.price = productPrice;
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
	
	
	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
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
				+String.format("%.2f", subTotal()));
		return sb.toString();
	}

}
