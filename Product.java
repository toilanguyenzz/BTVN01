/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package banhang;

/** 
 *
 * @author FPT
 */
public class Product {
   private String id;
    private String name;
    private double price;
    private double discount;

   
    public Product(String id, String name, double price, double discount) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.discount = discount;
    }

    public String getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public double getDiscount() {
        return discount;
    }
    
  
    public double getPriceDiscountfinal() {
        return this.price - (this.price * this.discount / 100);
    }
    
   
    public static void storeInfo() {
        System.out.println("Cửa hàng FunnyCode – FPT University");
    }
}

