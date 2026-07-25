package org.java;

enum Laptops {
    MACBOOK(2000), THINKPAD(1800), XBOX(1200), XPS(3000), IMAX;

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    private int price;
    //PARAMETERIZED CONSTRUCTOR
    Laptops(int price){
        this.price = price;
    }
    //DEFAULT CONSTRUCTOR
    Laptops(){
        price = 500;
    }
}
public class enumClass {
    public  static void main(String[] a){
        for(Laptops laptops: Laptops.values()){
            System.out.println("The name of various laptop models are:" + laptops +  " price quoted is: " + laptops.getPrice());
        }
    }

}
