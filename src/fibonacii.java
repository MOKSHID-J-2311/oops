public class recursive {
    public static void fibonaci(int n,int a,int b){
        if (n!=0){
            int c= a+b;
            System.out.println(c);
            fibonaci(n-1,b,c);
        }
    }
}

void main(String[] args) {
    recursive.fibonaci(10,-1,1);
}