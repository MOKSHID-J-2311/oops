// overloading


public class arithmetic {
   static int calculateAddition(int a,int b){
       return a+b;
   }
    static int calculateAddition(int a,int b,int c){
        return a+b+c;
   }
    static int calculateAddition(int a,int b,int c,int d){
        return a+b+c+d;
   }
}

void main(String[] args) {
    System.out.println("for two values :"+arithmetic.calculateAddition(5,6));
    System.out.println("for three values :"+arithmetic.calculateAddition(5,6,4));
    System.out.println("for four values :"+arithmetic.calculateAddition(5,6,4,9));
}
