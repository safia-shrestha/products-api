package uk.ac.westminster.products_api;
//A PhysicalProduct IS-A Product because it is extended from Product.
//Physical Product HAS-A Shopping Cart as the Physical Product would be inside the Shopping Cart.
public class PhysicalProduct extends Product implements Discountable{

    private double weightKg;
    private String dimentions;
    private double discountedPrice;

    public PhysicalProduct(){}

    public PhysicalProduct(Long id,String name,double price,double weightKg,String dimentions){
        super(id,name,price);
        this.weightKg=weightKg;
        this.dimentions=dimentions;
        this.discountedPrice = price;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public String getDimentions() {
        return dimentions;
    }

    @Override
    public String getSummary(){
        return "Physical: " + getName()
                + " | Weight: " + getWeightKg() + "kg";
    }

    @Override
    public void applyDiscount(double rate) {
        double capped = Math.min(rate, 0.20);
        this.discountedPrice = getPrice() * (1 - capped);
    }

    @Override
    public double getDiscountedPrice() {
        return discountedPrice;
    }

}


