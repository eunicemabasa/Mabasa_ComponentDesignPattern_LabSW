public class RestoApp {
    public static void main(String[] args) {

        // Leaves
        MenuComponent burger = new MenuItem("Classic Burger", 250.00);
        MenuComponent fries = new MenuItem("Large Fries", 85.00);
        MenuComponent soda = new MenuItem("Root Beer", 60.00);

        // Sub-Composite
        MenuCategory barkadaMeal = new MenuCategory("Barkada Solo Meal");
        barkadaMeal.add(burger);
        barkadaMeal.add(fries);
        barkadaMeal.add(soda);

        // Another Leaf
        MenuComponent sundae = new MenuItem("Vanilla Sundae", 45.00);

        // Top-Composite
        MenuCategory mainMenu = new MenuCategory("Main Menu");
        mainMenu.add(barkadaMeal);
        mainMenu.add(sundae);

        // Header
        System.out.println("--- MAIN MENU ---\n");

        // Print full structure (no duplicates)
        mainMenu.print();

        // Footer
        System.out.println("\n==============================");
        System.out.printf("Total Menu Value: ₱%.2f\n", mainMenu.getPrice());
    }
}