public class Main {
    public static void main(String[] args) {
        ProductInGrams sugar = () -> 200.0;
        System.out.println("Sugar: " + sugar.getGrams() + " г");

        ProductInCups flourInCups = new ProductInCups(2);

        ProductInGrams flour = new CupsToGramsAdapter(flourInCups);
        System.out.println("Flour: " + flour.getGrams() + " г");
    }
}