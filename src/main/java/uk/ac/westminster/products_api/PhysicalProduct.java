package uk.ac.westminster.products_api;
//A PhysicalProduct IS-A Product because it is extended from Product.
//Physical Product HAS-A Shopping Cart as the Physical Product would be inside the Shopping Cart.
public class PhysicalProduct extends Product {

    private double weightKg;
    private String dimentions;

    public PhysicalProduct(){}

    public PhysicalProduct(Long id,String name,double price,double weightKg,String dimentions){
        super(id,name,price);
        this.weightKg=weightKg;
        this.dimentions=dimentions;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public String getDimentions() {
        return dimentions;
    }
}


