package ArrayBag;

public class ArrayBagTest {

    public static void main(String[] args) {

        // Create a bag with capacity 6
        ArrayBag bag = new ArrayBag(6);

        // Add only 4 entries
        bag.addNewEntry(new Building("1 Main St", "Owner A"));
        bag.addNewEntry(new House("2 Park Rd", "Owner B", 3, true));
        bag.addNewEntry(new Shop("3 Market St", "Owner C", 8, 150));
        bag.addNewEntry(new Building("4 Hill Rd", "Owner D"));

        // Print the bag
        System.out.println("Initial Bag Contents:");
        System.out.println(bag);

        // Test some methods
        System.out.println("Current size: " + bag.getCurrentSize());
        System.out.println("Bag is empty: " + bag.isEmpty());

        // Test contains()
        Building testBuilding = new Building("1 Main St", "Any Owner");
        System.out.println("Contains 1 Main St: " + bag.contains(testBuilding));

        // Test remove()
        System.out.println("\nRemoved entry: " + bag.remove());

        // Print bag again
        System.out.println("\nBag After remove():");
        System.out.println(bag);
    }
}

