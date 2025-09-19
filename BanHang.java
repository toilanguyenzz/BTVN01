/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package banhang;

import java.util.Scanner;

/**
 *
 * @author FPT
 */
import java.util.Scanner;

public class BanHang {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Nhap ma san pham: ");
        String id = sc.nextLine();
        
        System.out.print("Nhap ten san pham: ");
        String name = sc.nextLine();
        
        System.out.print("nhap gia goc : ");
        double price = sc.nextDouble();

        System.out.print("nhap %giam gia: ");
        double discount = sc.nextDouble();
        
        
        Product product = new Product(id, name, price, discount);
        
        System.out.println("thong tin san pham");
        System.out.println("ma: " + product.getId());
        System.out.println("ten: " + product.getName());
        System.out.println("gia goc: " + product.getPrice());
        System.out.println("giam gia : " + product.getDiscount() + "%");
        
       
        System.out.println("gia sáu giam  " + product.getPriceDiscountfinal());
        
   
        Product.storeInfo();
        
        sc.close();
    }
}