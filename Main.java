package com.example.areacalculator;

import java.util.Scanner;

public class Main{
    public static void main(String[]args){
        
        
        double length =0;
        double width =0;
        double area;
        double base =0;
        double height =0;
        double radius =0;
        double side =0;
        double a =0;
        double b =0;
        int choice;
        
        Scanner scanner=new Scanner(System.in);
        
        System.out.println("Area calculator");
        
        System.out.println("1: rectangle");
        
        System.out.println("2: triangle");
        
        System.out.println("3: circle");
        
        System.out.println("4: parallelogram");
        
        System.out.println("5: square");
        
        System.out.println("6: trapezium");
        
        System.out.println("Choose an option: ");
        choice = scanner.nextInt();
        
         if(choice==1){
             
             System.out.println("Enter the length: ");
             length = scanner.nextDouble();
             
             System.out.println("Enter the width");
             width = scanner.nextDouble();
             
             area =length*width;
             System.out.printf("The area for your rectangle is %.3f",area);
             
         }
             
             else if(choice==2){
               
               System.out.println("Enter the height: ");
               height = scanner.nextDouble();
             
               System.out.println("Enter the base");
               base = scanner.nextDouble();
             
             area =(base/2)*height;
             System.out.printf("The area for your triangle is %.3f",area);
               
                 
             }
             
             else if(choice==3){
               
               System.out.println("Enter the radius: ");
               radius = scanner.nextDouble();
             
             area =Math.PI*Math.sqrt(radius);
             System.out.printf("The area for your circle is %.3f",area);
               
                 
             }
             
             else if(choice==4){
               
               System.out.println("Enter the height: ");
               height = scanner.nextDouble();
             
               System.out.println("Enter the base");
               base = scanner.nextDouble();
             
             area =base*height;
             System.out.printf("The area for your parallelogram is %.3f",area);
                 
             }
             
             else if(choice==5){
               
               System.out.println("Enter the side: ");
               side = scanner.nextDouble();
             
             area =side*side;
             System.out.printf("The area for your square is %.3f",area);
               
                 
             }
             
             else if(choice==6){
               
               System.out.println("Enter the side a: ");
               a = scanner.nextDouble();
             
               System.out.println("Enter the side b");
               b = scanner.nextDouble();
               
               System.out.println("Enter the height");
               height = scanner.nextDouble();
             
             area =(a+b)/2*height;
             System.out.printf("The area for your trapezium is %.3f",area);
               
                 
             }
             
             else{
               
               System.out.println("That is not a valid choice");
               
             }
             
         }
         
     }