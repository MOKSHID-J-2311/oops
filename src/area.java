// overloading


import java.util.*;
public class area {
    static double
    areas(double radius){
        return 3.14*radius*radius;
    }
    static int areas(int side){
        return side*side;
    }
    static int areas(int length ,int breadth , int height){
        return breadth*length*height;
    }
}

void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("circle area :"+area.areas(5.0));
    System.out.println("square area :"+area.areas(4));
    System.out.println("rectangle area :"+area.areas(2,3,2));
}
