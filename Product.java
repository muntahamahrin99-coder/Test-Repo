import java.time.LocalDate;

public class Product {
    public int id;
    public String name;
    public double price;
    public int quantity;
    public String category;
    public String description;


    public void printData () {
        System.out.println(
            " ID:" + id 
        );
          System.out.println(
            " Name:" + name 
        );
    }

    @Override
    public String toString() {
        return "Product [id=" + id + ", name=" + name + ", price=" + price + ", quantity=" + quantity + ", category="
                + category + ", description=" + description + ", getClass()=" + getClass()
                + ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
    }

    public static void main(String[] args) {

        Product p1 = new Product();

        p1.id = 1;
        p1.name = "Laptop";
        p1.price = 75000.0;
        p1.quantity = 5;
        p1.category = "Electronics";
        p1.description = "Dell Core i5 ";
        p1.printData();

        System.out.println(p1);
    }
}
