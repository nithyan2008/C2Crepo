//Algoritm
// 1.start
// 2.get five subject marks from the user
// 3.and fix the maxmark
// 4.calculate the percentage= (total / maxmark)*100
// 5.print the result
// 6.stop
class D2P7Percentage {
    public static void main(String[] args){
        int s1= 80, s2= 90, s3= 91, s4= 59, s5= 70;
        int MaxMark = 500;
        int total =s1+s2+s3+s4+s5;
        double Percentage = (((double)total / MaxMark)*100);
        System.out.println("Percentage is " + Percentage);
    }
}
