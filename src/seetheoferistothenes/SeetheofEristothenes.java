/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package seetheoferistothenes;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collection;
/**
 *
 * @author Andre
 */


public class SeetheofEristothenes {
static ArrayList<Integer> multiply(int limit, int i){
ArrayList<Integer> multiples = new ArrayList<Integer>();
int count =i;
while(count<=limit){
    count+=i;
  
     multiples.add(count);
}
return multiples;
}
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner scan=new Scanner(System.in);
        System.out.println("Input prime ceiling");
        int limit= scan.nextInt();
        ArrayList<Integer> allMultiples= new ArrayList<Integer>();
      
        for(int i=2; i<limit;i++){

           System.out.println(i);
            ArrayList<Integer> NewMultiples = multiply(limit, i);
            int count=i+1;
            allMultiples.addAll(NewMultiples);
            
            while(allMultiples.contains(count)){
                i++;
                count++;}
        }
    }
    
}
