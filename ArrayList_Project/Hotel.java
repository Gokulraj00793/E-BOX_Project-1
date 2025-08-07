package ArrayList_Project;


public class Hotel {
    String hotelname;
    String hotelownername;
    String hotelservent;
    String product1;
    String product2;
    String profit;
    String loss;

    public Hotel(String hotelname, String hotelownername, String hotelservent,
                 String product1, String product2, String profit, String loss) {
        this.hotelname = hotelname;
        this.hotelownername = hotelownername;
        this.hotelservent = hotelservent;
        this.product1 = product1;
        this.product2 = product2;
        this.profit = profit;
        this.loss = loss;
    }

    public void display() {
        System.out.format("%-12s %-15s %-10s %-15s %-15s %-8s %-8s\n",
                hotelname, hotelownername, hotelservent, product1, product2, profit, loss);
    }
}
