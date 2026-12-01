package prod_cons;


public class Order {
    
    int id;
    String customerName;
    String foodItem;
    int quantity;
    
    static String orderStatus;

    Order(int id, String customerName, String foodItem,int quantity){

        this.id = id;
        this.customerName = customerName;
        this.foodItem = foodItem;
        this.quantity = quantity;

    }

    public String getCustomerName() {
        return customerName;
    }public String getFoodItem() {
        return foodItem;
    }public int getId() {
        return id;
    }public int getQuantity() {
        return quantity;
    }

    void OrderStatus(){

    }

    public String toString(){
        String str = "OrderID : "+this.id+" Customer Name : "+this.customerName+" FoodItem : "+this.foodItem+" Quantity : "+this.quantity;
        return str;
    }
}
