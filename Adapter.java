class CupsToGramsAdapter implements ProductInGrams {
    private final ProductInCups product;
    private static final double GRAMS_PER_CUP = 120.0;

    public CupsToGramsAdapter(ProductInCups product) {
        this.product = product;
    }
    @Override
    public double getGrams() {
        return product.getCups() * GRAMS_PER_CUP;
    }
}