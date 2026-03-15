package ArrayBag;

public final class ArrayBag implements BagInterface {

    private Building[] bag;
    private int numberOfEntries;
    private static final int DEFAULT_CAPACITY = 25;

    // Safety: prevent creation of an excessively large bag
    private static final int MAX_CAPACITY = 10000;

    // Safety: tracks whether the object was constructed correctly
    private boolean initialised = false;

    public ArrayBag() {this(DEFAULT_CAPACITY);}

    public ArrayBag(int capacity) {

        // Safety: stop invalid or over-sized capacity requests
        if (capacity <= 0 || capacity > MAX_CAPACITY) {
            throw new IllegalStateException(
                    "Attempt to create a bag with invalid capacity");
        }

        bag = new Building[capacity];
        numberOfEntries = 0;

        // Safety: mark object as ready only after successful setup
        initialised = true;
    }

    // Safety: shared check used by methods before they work with the bag
    private void checkInitialisation() {
        if (!initialised) {
            throw new SecurityException(
                    "ArrayBag object is not initialised properly");
        }
    }

    @Override
    public int getCurrentSize() {
        checkInitialisation();
        return numberOfEntries;
    }

    @Override
    public boolean isEmpty() {
        checkInitialisation();
        return numberOfEntries == 0;
    }

    @Override
    public boolean addNewEntry(Building newEntry) {
        checkInitialisation();

        if (isArrayFull()) {
            return false;
        } else {
            bag[numberOfEntries] = newEntry;
            numberOfEntries++;
            return true;
        }
    }

    private boolean isArrayFull() {
        checkInitialisation();
        return numberOfEntries == bag.length;
    }

    @Override
    public String toString() {
        checkInitialisation();

        String result = "Bag contains:\n";
        for (int i = 0; i < numberOfEntries; i++) {
            result += bag[i] + "\n";
        }
        return result;
    }

    @Override
    public int getFrequencyOf(Building anEntry) {
        checkInitialisation();

        int counter = 0;
        for (int i = 0; i < numberOfEntries; i++) {
            if (anEntry.equals(bag[i])) {
                counter++;
            }
        }
        return counter;
    }

    @Override
    public boolean contains(Building anEntry) {
        checkInitialisation();

        for (int i = 0; i < numberOfEntries; i++) {
            if (anEntry.equals(bag[i])) {
                return true;
            }
        }
        return false;
    }

    @Override
    public Building remove() {
        checkInitialisation();

        if (isEmpty()) {
            return null;
        }

        Building result = bag[numberOfEntries - 1];
        bag[numberOfEntries - 1] = null;
        numberOfEntries--;
        return result;
    }

    @Override
    public boolean remove(Building anEntry) {
        checkInitialisation();

        int index = getIndexOf(anEntry);

        if (index == -1) {
            return false;
        }

        bag[index] = bag[numberOfEntries - 1];
        bag[numberOfEntries - 1] = null;
        numberOfEntries--;
        return true;
    }

    @Override
    public void clear() {
        checkInitialisation();

        for (int i = 0; i < numberOfEntries; i++) {
            bag[i] = null;
        }
        numberOfEntries = 0;
    }

    private int getIndexOf(Building anEntry) {
        checkInitialisation();

        for (int i = 0; i < numberOfEntries; i++) {
            if (anEntry.equals(bag[i])) {
                return i;
            }
        }
        return -1;
    }
}

