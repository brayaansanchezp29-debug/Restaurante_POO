public class Dish {
    String name;
    String category;
    double price;
    
    public Dish(String name, String category, double price) {
        this.name = name;
        this.category = category;
        this.price = price;
    }
    
    public void showInfo() {
        System.out.println("================================");
        System.out.println("Plato: " + name);
        System.out.println("Categoría: " + category);
        System.out.println("Precio: $" + String.format("%.0f", price));
        System.out.println("================================");
    }
}