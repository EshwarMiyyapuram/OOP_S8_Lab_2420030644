package lab5;
class Order {
    void printDetails() {
        System.out.println("Order: Basic order information");
    }
}
class OnlineOrder extends Order {
    void printDetails() {
        super.printDetails();
        System.out.println("OnlineOrder: Includes delivery details");
    }
}

public class Orderdemo {
    public static void main(String[] args) {
        OnlineOrder myOrder = new OnlineOrder();
        myOrder.printDetails();
    }
}
