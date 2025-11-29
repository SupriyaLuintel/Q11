import java.util.Scanner;

/**
 * Write a description of class Cinema here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Cinema
{
    public static void main(String[] args){
        Scanner input= new Scanner(System.in);
        System.out.println("Enter your age group:");
        char age_group=input.nextLine().charAt(0);
        System.out.println("Enter movie language:");
        char language=input.nextLine().charAt(0);
        System.out.println("Are you a student? (yes or no) ");
        char check=input.nextLine().charAt(0);
        System.out.println("Is it a festival day? (yes or no)");
        char festival=input.nextLine().charAt(0);
        double price=0;
        
        if(age_group=='c'){
            price=150;
        }    
        else if(age_group=='a'){
            price=250;
        }
        else if (age_group=='s'){
            price=200;
        }
        if (language=='h'){
            price+=50;
        }
        else if(language=='e'){
            price+=100;
        } 
        boolean Student=(check=='y')?true:false;
        boolean fest=(festival=='y')?true:false;
        if (Student){
            price=price-(0.2*price);
        }
        if (fest){
            price=price-(0.15*price);
            
        }
        System.out.println("Congrats! your final ticket price is: "+price);
    }
        }
       
    
          
        
        
            
        
    
