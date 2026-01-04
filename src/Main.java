public class Main {
    public static void main(String[] args) {

        Inventory inventory = new Inventory();

//        Item item1 = new Item("Apple", 20);
//        Fruit fruit = new Fruit( "Sword", 20, "Fuji");
//        Weapon weapon = new Weapon("Sword", 2, 75, "Melee");

        inventory.addItem(item1);
        inventory.addItem( "Sword", 20, "Fuji");
        inventory.addItem("Sword", 2, 75, "Melee");

        inventory.displayInventory();
    }
}