//import java.util.*;;
public class person {
    int age;
    String name;
    person(int a,String b){
        this.age=a;
        this.name=b;
    }
}
class abc{
    static void main(String[] args) {
      //  Scanner sc = new Scanner(System.in);
        person obj = new person(20,"AAAAA");
        System.out.println("person name:"+obj.name);
        System.out.println("person age:"+obj.age);
    }
}
