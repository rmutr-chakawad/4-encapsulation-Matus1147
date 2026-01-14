import java.util.ArrayList;

public class pizza {

    final private int maxtopping = 10;
    private ArrayList<String> toppings = new ArrayList<String>();
    private int totalToppings;


    public pizza() {
        totalToppings = 0;
    }


    public void addTopping(String topping) {
        if (totalToppings < maxtopping) {
            toppings.add(topping);
            totalToppings++;
        } else {
            System.out.println("ไม่สามารถเพิ่มเครื่องปรุงได้เกิน " + maxtopping + " อย่าง");
        }
    }


    public int getTotalToppings() {
        return totalToppings;
    }


    public double getPrice() {
        if (totalToppings <= 0) {
            return 100;
        } else {
            return 100 + totalToppings * 10;
        }
    }


    public void printAllTopping() {
        if (totalToppings == 0) {
            System.out.println("ไม่มีเครื่องปรุง");
        } else {
            System.out.println("รายการเครื่องปรุง:");
            for (String topping : toppings) {
                System.out.println("- " + topping);
            }
        }
    }
}
