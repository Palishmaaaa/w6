package workshop7;


public class ram
{
    String brand;
    int RAM;        
    double price;
    public ram(String brand, int RAM, double price) {
        this.brand = brand;
        this.RAM = RAM;
        this.price = price;
}
void display() {
        System.out.println("Brand: " + brand );
        System.out.println("RAM: " + RAM + "GB" );
        System.out.println ("Price: $" + price);
}
}