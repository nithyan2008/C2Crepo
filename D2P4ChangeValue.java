//Algorithm
// 1.start
// 2.get two variable value from the user
// 3.cereate an third variable and stor the first value
// 4.first value is exchanged with the second value
// 5.stop
 class D2P4ChangeValue {
    public static void main(String[] args){
        int a=10;
        int b=20;
        int temp = a;
        a=b;
        b=temp;
        System.out.println("After swapping: a = " + a + ", b = " + b);
    }    
}
