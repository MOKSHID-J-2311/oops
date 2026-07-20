 // inheritance




import java.util.*;
public class mathOperation {
    int result;
    public void add(int a ,int b){
        result = a+b;
        System.out.println("sum ="+ result);
    }
}
public class subtract extends mathOperation{
    public void subtract(int a, int b) {
        result= a-b;
        System.out.println("sub ="+result);
    }
}
void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("enter the value of A :");
    int a= sc.nextInt();
    System.out.print("enter the value of B :");
    int b = sc.nextInt();

    subtract my= new subtract();
    my.add(a,b);
    my.subtract(a,b);
}