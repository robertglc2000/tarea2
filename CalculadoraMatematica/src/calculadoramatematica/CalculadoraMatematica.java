/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculadoramatematica;


import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class CalculadoraMatematica {
    //atributos privados
    
       private double numero1;
       private double numero2;
       
    // constructor por defecto
       
      public CalculadoraMatematica() {
      this.numero1=0;
      this.numero2=0;
      }
      
      //metodo para establecer numero
      
      public void EstablecerNumeros( double numero1, double numero2) {
          this.numero1= numero1;
          this.numero2=numero2;
      }
      
      //establecimiento de metodos
      
      public double suma() {
          return numero1+numero2;
      }
      
      public double resta() {
      return numero1-numero2;
      }
      
      public double multiplicar() {
      return numero1*numero2;
      }
      
      public double division() {
          if(numero2 ==0) System.out.println("numero invalido");
          
      return numero1/numero2;
      }
      
 
      
 
    public static void main(String[] args) {
        //creamos el scanner y definimos las variables para poder usar el menu
        
        
        Scanner entrada = new Scanner(System.in);
        CalculadoraMatematica calculadora = new CalculadoraMatematica();
        
         //declaramos opcion para usarlo en el Swicth
         
        int opcion;
        double numero1;
        double numero2;
        
        //hacemos el do-while para realizar el menu
        
        do{
            /*
                Menu con el Do-While
                        */
            System.out.println("\n''MENU DE OPCIONES");
            System.out.println("1. Ingresar numeros");
            System.out.println("2.Sumar");
            System.out.println("3.Restar");
            System.out.println("4.Multiplicar");
            System.out.println("5.Dividir");
            System.out.println("0.Salir");
            opcion = entrada.nextInt();
            
           
               // Aplicamos el Switch y la pasamos opcion por parametro
  
        switch(opcion) {
            
            //se aplican los case
            // en el case 1 se ingresan los numeros
            
            case 1:
                System.out.println("ingrese el primer numero");
                numero1=entrada.nextDouble();
                System.out.println("ingrese el segundo numero");
                numero2=entrada.nextDouble();
                calculadora.EstablecerNumeros(numero1, numero2);
                System.out.println("numero ingresados correctaente");
                break;
                
                /*
                   apartir del case 2 , se llaman los metodos creados anteriormente 
                */
            case 2:
                System.out.println("el resultado de la suma es "+ calculadora.suma());
                break;
                
            case 3: 
                System.out.println("el resultado de la resta es " + calculadora.resta());
                break;
             
            case 4:
                System.out.println("el resultado de la multiplicacion es "+calculadora.multiplicar());
                break;
             
            case 5:
                System.out.println("el resultado de la division es " + calculadora.division());
                break;
                 
                //opcion 0 para salir de Menu
                
            case 0:
                System.out.println("cerrado");
                break;
       
                
                
        } }while(opcion !=0); //dentro del while es si la opcion es diferente a 0
        

    }
    
}
