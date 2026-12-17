
public class ArrayListImplementation {

    private int[] arr;
    private int size;

    ArrayListImplementation() {
        this.size = 0;
        arr = new int[0];
    }

    // Add element
    public void add(int num) {

        if (arr.length == size) {
            grow();
        }

        arr[size++] = num;
    }

    // Increase capacity
    public void grow() {

        int newCapacity = (arr.length == 0)
                ? 1
                : arr.length * 2;

        int[] newArray = new int[newCapacity];

        for (int i = 0; i < size; i++) {
            newArray[i] = arr[i];
        }

        arr = newArray;
    }

    // Get element by index
    public int get(int index) {

        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }

        return arr[index];
    }

    // Current size
    public int size() {
        return size;
    }

    // Display elements
    public void display() {

        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        ArrayListImplementation list =
                new ArrayListImplementation();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        list.display();

        System.out.println(list.get(2));
        System.out.println(list.size());
    }
}
