public class Calculator {

        //Method that adds two numbers
        public static int add(int a, int b){
            return a+b;
        }

        //Methot that subtracts two numbers
        public static int subtract(int a, int b){
            return a-b;
        }

        public static void main(String[] args){
            //Displaying results of each operation
            System.out.println("Addition: " +add(10,5));
            System.out.println("Subtraction: " +subtract(10,5));
        }
    }

