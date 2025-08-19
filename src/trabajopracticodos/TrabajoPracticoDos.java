/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabajopracticodos;

import java.util.Scanner;

/**
 *
 * @author SFC
 */
public class TrabajoPracticoDos {
    
    //METODO EJERCICIO 13
           static double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};

       public static void mostrarPrecios(int indice){
       
       if (indice >= precios.length ){
        return;
        }
           System.out.println("Precio: " + precios[indice]);
           
           mostrarPrecios(indice + 1);
}
    
    //METODO EJERCICIO 11
    static double DESCUENTO = 0.10;
    
    public static void CalcularDescuentoEspecial(double precio){
        double descuentoAplicado = precio * DESCUENTO;
        double precioFinal = precio - descuentoAplicado;
        
        System.out.println("El descuento especial aplicado es: " + descuentoAplicado);
        System.out.println("El precio final con descuento es: " + precioFinal);
    }
    
    
    
    //METODO EJERCICIO 10 ACTUALIZA STOCK
    public static int actualizarStock(int stockActual, int cantidadVendida, int cantidadRecibida){
           int nuevoStock = stockActual - cantidadVendida + cantidadRecibida;
           return nuevoStock;
    }
    
    //METODO EJERCICIO 9 CALCULA COSTO ENVIO
    public static double calcularCostoEnvio (double peso, String zona){
        double costoEnvio = 0.0;
        
        if(zona.equalsIgnoreCase("Nacional")){
            costoEnvio = peso * 5;
        }else if (zona.equalsIgnoreCase("Internacional")){
            costoEnvio = peso * 10;
        }else{
            System.out.println("Zona invalida.");
        }
        return costoEnvio;
    }
    
    public static double calcularTotalCompra (double precioProducto, double costoEnvio){
        return precioProducto + costoEnvio;
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        //EJERCICIO 1 
        /*System.out.println("Ingrese un año: ");
        int anio = input.nextInt();
        
        if ((anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0)){
            System.out.println("El año " + anio + " es bisiesto.");
        }else{
            System.out.println("El año " + anio + " no es bisiesto.");*/

        //EJERCICIO 2 
        /*System.out.println("Ingrese el primer numero: ");
        int num1 = input.nextInt();
        
        System.out.println("Ingrese el segundo numero: ");
        int num2 = input.nextInt();
        
        System.out.println("Ingrese el tercer numero:");
        int num3 = input.nextInt();
        
        int mayor;
        
        if (num1 >= num2 && num1 >= num3){
            mayor = num1;
        }else if (num2 >= num1 && num2 >= num3){
            mayor = num2;
        }else{
            mayor = num3;
        }
        System.out.println("El mayor es: "+ mayor);  */
        

        //EJERCICIO 3
        /* System.out.println("Ingrese su edad: ");
        int edad = input.nextInt();
        
        if (edad < 12){
            System.out.println("Eres un niño.");
        }else if (edad >= 12 && edad <= 17){
            System.out.println("Eres un adolecente.");
        }else if(edad >= 18 && edad <= 59){
            System.out.println("Eres un adulto.");
        }else{
            System.out.println("Eres un adulto mayor.");
        }*/
        
        
        //EJERCICIO 4
        /*System.out.println("Ingrese el precio del producto: ");
        double precio = input.nextDouble();
        
        System.out.println("ingrese la categoria del producto: ");
        char categoria = input.next().toUpperCase().charAt(0);
        
        double descuento = 0;
        
        if (categoria == 'A') {
            descuento = 0.10; 
        } else if (categoria == 'B') {
            descuento = 0.15; 
        } else if (categoria == 'C') {
            descuento = 0.20;
        } else {
            System.out.println("Categoría inválida.");
        }
        double montoConDescuento = precio * descuento;
        double precioFinal = precio - montoConDescuento;
        
        System.out.println("El precio original es :" + precio );
        System.out.println("El descuencuento por la categoria " + categoria + " es: " + (descuento * 100) + " % ");
        System.out.println("El precio final es: " + precioFinal);*/
       
        
        //EJERCICIO 5
        /*int numero;
        int suma = 0;

        System.out.println("Ingrese un numero, 0 para termina: ");
        numero = input.nextInt();

        while (numero != 0) {
            if (numero % 2 == 0) {
                suma = suma + numero;
            }
            System.out.println("Ingrese un numero, 0 para terminar: ");
            numero = input.nextInt();
        }
        System.out.println("La suma de los numeros pares ingresados es: " + suma);*/

        
        //EJERCICIO 6 
       /* int positivos = 0;
        int negativos = 0;
        int ceros = 0;
        
        for (int i = 1; i <=10; i++ ){
            
            System.out.println("Ingrese un numero: ");
            int numero = input.nextInt();
            
            if (numero > 0){
                positivos ++;
            }else if (numero < 0){
                negativos ++;
            } else {
                ceros ++;
                }
        
    }
        System.out.println("Positivos:" + positivos);
        System.out.println("Negativos: " + negativos);
        System.out.println("ceros: " + ceros);*/

       //EJERCICIO 7
      /* int nota;
       
       do {
           System.out.println("Ingrese la nota (0 - 10): ");
           nota = input.nextInt();
           
           if (nota < 0 || nota > 10 ){
               System.out.println("Nota invalida, ingrese una nota entre 0 y 10.");
           }
       } while (nota < 0 || nota > 10);
        System.out.println("No guardada" + nota );*/
      
      //EJERCICIO 10
       /* System.out.println("Ingrese el stock actual del producto:");
        int stockActual = input.nextInt();
        
        System.out.println("Ingrese la cantida vendida: ");
        int cantidadVendida = input.nextInt();
        
        System.out.println("Ingrese la cantidad recibida: ");
        int cantidadRecibida =input.nextInt();
        
        int nuevoStock = actualizarStock(stockActual, cantidadVendida, cantidadRecibida);
        
        System.out.println("El nuevo stock del producto es: " + nuevoStock );*/
       
       //EJERCICIO 9 
        /*System.out.println("Ingrese el precio del producto: ");
        double precioProducto = input.nextDouble();
        
        System.out.println("Ingrese el peso del paquete en kg: ");
        double peso = input.nextDouble();
        
        System.out.println("Ingrese la zona: nacional/internacional: ");
        String zona = input.next();
        
        double costoEnvio = calcularCostoEnvio (peso, zona);
        double total = calcularTotalCompra (precioProducto, costoEnvio);
        
        System.out.println("El costo del envio es : " + costoEnvio);
        System.out.println("El total a pagar es: " + total);*/
       
       //EJERCICIO 11
       /* System.out.println("Ingrese el precio del producto: ");
        double precio = input.nextDouble();
        
        
       CalcularDescuentoEspecial(precio);*/
       
       //EJERCICIO 12
       /*double []precios = {199.99, 299.5, 149.75, 399.0, 89.99};
       
        System.out.println("Precios originales: ");
        for (int i = 0; i < precios.length; i++){
            System.out.println("Precio: " + precios[i]);
        }
        
        precios [2] = 129.99;
        
        System.out.println("Precios modificados: " );
        for (int i = 0; i < precios.length; i++){
            System.out.println("Precio: " + precios[i]);
        }*/
       
    
       //EJERCICIO 13

        System.out.println("Precios originales:");
        mostrarPrecios(0);  

        // c) Modificar un precio (el tercer producto -> índice 2)
        precios[2] = 129.99;

        // Mostrar precios modificados
        System.out.println("Precios modificados:");
        mostrarPrecios(0);
 
    }
    
}
       


    

