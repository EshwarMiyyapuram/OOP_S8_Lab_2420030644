package lab5;
class Transport {
    public void ticketPrice() {
        System.out.println("Transport ticket price.");
    }
}
class Bus extends Transport {
    public void ticketPrice() {
        System.out.println("Bus ticket price: ₹40");
    }
}
class Train extends Transport {
    public void ticketPrice() {
        System.out.println("Train ticket price: ₹100");
    }
}
public class Inheritance  {
    public static void main(String[] args) {
        Bus bus = new Bus();
        Train train = new Train();
        bus.ticketPrice();   
        train.ticketPrice(); 
    }
}

