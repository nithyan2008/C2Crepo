//Algoritm
// 1.start
// 2.give two value to the variable
// 3.now a = a+b; b = a-b; a = a-b;
// 4.print the statement
// 5.stop
 class D2P5ChangeWithout {
    public static void main(String[] args){
        int a = 10;
        int b = 20;
        a = a+b;
        b= a-b;
        a= a-b;
        System.out.println("the value a=" +a+ "b=" +b);
    }
    
}
