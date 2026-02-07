/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.taller2_1;

import java.util.Scanner;

/**
 *
 * @author juan
 */
public class Taller2_1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Ingrese nombre del cliente");
        String nombre = sc.nextLine();
        
        System.out.println("Ingrese producto a llevar");
        String producto = sc.nextLine();
        
        System.out.println("Ingrese cantidad de productos a llevar");
        int numproductos = sc.nextInt();
        
        System.out.println("Ingresa el precio unitario del producto");
        double punitario = sc.nextDouble();
        
        System.out.println("*****Bienvenido a la tienda doña María****");
        System.out.println("Nombre del cliente: " + nombre);
        System.out.println("Producto: " + producto);
        System.out.println("Cantidad de productos: " + numproductos);
        System.out.println("Precio unitario: " + punitario);      
        
        double subtotal = punitario * numproductos;
        double descuento;
        
        if (numproductos > 5) {
            
          descuento = subtotal * 0.10; } else { 
            descuento = 0;}
    
          
          
          
          double  total = subtotal - descuento;
          
          
          System.out.println("***** Factura ******");
          System.out.println("Cliente: " + nombre);
          System.out.println("Subtotal: " + subtotal);
          System.out.println("Descuento: " + descuento);
          System.out.println("Total a pagar: " + total);
          
          
    
    }
}
