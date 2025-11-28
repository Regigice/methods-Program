import java.util.Scanner;
public class Main {

   //method = a block of reusable code that is executed when called()

    public static void main(String[] args){


         int age = 12;

         if(ageCheck(age)){
             System.out.println("you may sign up for a credit card");
         }

         else{
             System.out.println("you must be 21 to sign up");
         }
    }


  static   void happybirthday(String birthdayboy, int age ){

        System.out.println("happy birthday to you" + birthdayboy);
        System.out.println("happy birthday dear you");
        System.out.println("you are " + age + " years old");
        System.out.println("happy birthday to you!\n");
    }

   static  double square(double number ){

        return number * number;
    }

    static double cube(double number){
        return number * number * number;
    }

   static  String getFullName(String firstName, String lastName){

        return firstName + " " + lastName;
    }

    static boolean ageCheck(int age ){

         if(age >= 18){
             return true;
         }

         else{
             return false;
         }
    }
}
