public class Main {
    public static void main(String[] args) {
        System.out.println("RESTAURANTE SABORES DEL VALLE");
        
        Dish plato1 = new Dish("Bandeja Paisa", "Plato Fuerte", 28000);
        Dish plato2 = new Dish("Ajiaco Santafereño", "Sopa", 22000);
        
        plato1.showInfo();
        plato2.showInfo();
    }
}