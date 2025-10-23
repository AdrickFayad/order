package entities;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import entities.enums.OrderStatus;

public class Order {

	public SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH/mm/ss");
	private Date moment = new Date();
	private OrderStatus status;
	
	private List <OrderItem> orderItem = new ArrayList<OrderItem>();
	
	public Order () {
		
	}
	
	public Order( OrderStatus status) {
		
		this.status = status;
	}

	public Date getMoment() {
		return moment;
	}

	public void setMoment(Date moment) {
		this.moment = moment;
	}

	public OrderStatus getStatus() {
		return status;
	}

	public void setStatus(OrderStatus status) {
		this.status = status;
	}

	public List<OrderItem> getOrderItem() {
		return orderItem;
	}
	
	public void addItem(OrderItem item) {
		
	}
	
    public void removeItem(OrderItem item) {
		
	}
    
    public Double total() {
    
    	double totalPrice = 0;
    	for (OrderItem o : orderItem) {
    		totalPrice += o.subTotal();
    	}
    	return totalPrice;
    }
	
}
