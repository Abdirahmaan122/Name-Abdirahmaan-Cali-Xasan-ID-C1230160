public class StackTester {
    public static void main(String[] args) {
        DoubleStack numbers = new DoubleStack(4);

        numbers.add(10.5);
        numbers.add(22.3);
        numbers.add(45.9);
        numbers.add(5.2);
        numbers.add(100.0);

        numbers.showItems();




    }
}
