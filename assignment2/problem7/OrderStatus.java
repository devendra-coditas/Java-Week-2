package assignment2.problem7;

public enum OrderStatus {

	PLACED("Order has been Placed!"),
	SHIPPED("Order has been Shipped!"),
	DELIVERED("Order has been Delivered!"),
	CANCELLED("Order has been Cancelled!");
	private String message;
	

	private OrderStatus(String message) {
		this.message=message;
	}
	String getmessage()
	{
		return message;
	}
	

}
